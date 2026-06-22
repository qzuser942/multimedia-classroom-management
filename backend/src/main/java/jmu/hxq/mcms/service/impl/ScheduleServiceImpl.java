package jmu.hxq.mcms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jmu.hxq.mcms.common.BusinessException;
import jmu.hxq.mcms.entity.Schedule;
import jmu.hxq.mcms.mapper.ScheduleMapper;
import jmu.hxq.mcms.service.ScheduleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * 课表服务实现
 */
@Service
public class ScheduleServiceImpl implements ScheduleService {

    private static final Logger log = LoggerFactory.getLogger(ScheduleServiceImpl.class);

    @Autowired
    private ScheduleMapper scheduleMapper;

    @Override
    public IPage<Schedule> pageQuery(Integer pageNum, Integer pageSize, String keyword) {
        LambdaQueryWrapper<Schedule> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Schedule::getCourseName, keyword)
                    .or().like(Schedule::getCourseNo, keyword)
                    .or().like(Schedule::getDepartment, keyword);
        }
        wrapper.orderByDesc(Schedule::getId);
        return scheduleMapper.selectPage(new Page<>(pageNum, pageSize), wrapper);
    }

    @Override
    public Schedule getById(Integer id) {
        return scheduleMapper.selectById(id);
    }

    @Override
    public boolean add(Schedule schedule) {
        // 排课冲突检测：同一教室同一时间段不能安排多门课
        checkConflict(schedule);
        int rows = scheduleMapper.insert(schedule);
        log.info("新增排课: {}-{}-{}周{}-{}-{}",
                schedule.getCourseName(), schedule.getClassroomId(),
                schedule.getDayOfWeek(), schedule.getTimeSlot(),
                schedule.getWeekType(), rows);
        return rows > 0;
    }

    @Override
    public boolean update(Schedule schedule) {
        Schedule old = scheduleMapper.selectById(schedule.getId());
        if (old == null) {
            throw new BusinessException("排课记录不存在");
        }
        // 如果时间或教室变了，重新检测冲突
        if (!old.getClassroomId().equals(schedule.getClassroomId())
                || !old.getDayOfWeek().equals(schedule.getDayOfWeek())
                || !old.getTimeSlot().equals(schedule.getTimeSlot())) {
            checkConflict(schedule);
        }
        int rows = scheduleMapper.updateById(schedule);
        log.info("更新排课: {}, 影响行数: {}", schedule.getId(), rows);
        return rows > 0;
    }

    @Override
    public boolean delete(Integer id) {
        Schedule schedule = scheduleMapper.selectById(id);
        if (schedule == null) {
            throw new BusinessException("排课记录不存在");
        }
        int rows = scheduleMapper.deleteById(id);
        log.info("删除排课: {}, 影响行数: {}", id, rows);
        return rows > 0;
    }

    @Override
    public List<Schedule> findByClassroomId(Integer classroomId) {
        return scheduleMapper.findByClassroomId(classroomId);
    }

    @Override
    public List<Schedule> findByTeacherId(Integer teacherId) {
        return scheduleMapper.findByTeacherId(teacherId);
    }

    @Override
    public List<Schedule> findBySemester(String semester, String academicYear) {
        return scheduleMapper.findBySemester(semester, academicYear);
    }

    /**
     * 排课冲突检测
     */
    private void checkConflict(Schedule schedule) {
        int count = scheduleMapper.countByClassroomAndTime(
                schedule.getClassroomId(), schedule.getDayOfWeek(), schedule.getTimeSlot());
        if (count > 0) {
            throw new BusinessException("排课冲突：该教室在周" + numberToChinese(schedule.getDayOfWeek())
                    + "的" + schedule.getTimeSlot() + "节已有课程安排");
        }
    }

    private String numberToChinese(Integer day) {
        String[] days = {"", "一", "二", "三", "四", "五", "六", "日"};
        return day >= 1 && day <= 7 ? days[day] : String.valueOf(day);
    }
}
