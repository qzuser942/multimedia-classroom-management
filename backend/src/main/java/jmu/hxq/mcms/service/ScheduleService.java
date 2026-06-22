package jmu.hxq.mcms.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import jmu.hxq.mcms.entity.Schedule;

import java.util.List;

/**
 * 课表服务接口
 */
public interface ScheduleService {

    /** 分页查询 */
    IPage<Schedule> pageQuery(Integer pageNum, Integer pageSize, String keyword);

    /** 根据ID查询 */
    Schedule getById(Integer id);

    /** 新增（含排课冲突检测） */
    boolean add(Schedule schedule);

    /** 更新 */
    boolean update(Schedule schedule);

    /** 删除 */
    boolean delete(Integer id);

    /** 根据教室查询课表 */
    List<Schedule> findByClassroomId(Integer classroomId);

    /** 根据教师查询课表 */
    List<Schedule> findByTeacherId(Integer teacherId);

    /** 根据学期查询 */
    List<Schedule> findBySemester(String semester, String academicYear);
}
