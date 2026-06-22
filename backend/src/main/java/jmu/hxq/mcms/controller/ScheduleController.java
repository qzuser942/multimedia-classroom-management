package jmu.hxq.mcms.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import jmu.hxq.mcms.common.Result;
import jmu.hxq.mcms.entity.Schedule;
import jmu.hxq.mcms.service.ScheduleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 课表（排课）管理控制器
 */
@RestController
@RequestMapping("/schedule")
public class ScheduleController {

    private static final Logger log = LoggerFactory.getLogger(ScheduleController.class);

    @Autowired
    private ScheduleService scheduleService;

    @GetMapping("/page")
    public Result<IPage<Schedule>> page(@RequestParam(defaultValue = "1") Integer pageNum,
                                        @RequestParam(defaultValue = "10") Integer pageSize,
                                        @RequestParam(required = false) String keyword) {
        return Result.success(scheduleService.pageQuery(pageNum, pageSize, keyword));
    }

    @GetMapping("/{id}")
    public Result<Schedule> getById(@PathVariable Integer id) {
        return Result.success(scheduleService.getById(id));
    }

    /**
     * 按教室查询课表
     */
    @GetMapping("/classroom/{classroomId}")
    public Result<List<Schedule>> findByClassroom(@PathVariable Integer classroomId) {
        return Result.success(scheduleService.findByClassroomId(classroomId));
    }

    /**
     * 按教师查询课表
     */
    @GetMapping("/teacher/{teacherId}")
    public Result<List<Schedule>> findByTeacher(@PathVariable Integer teacherId) {
        return Result.success(scheduleService.findByTeacherId(teacherId));
    }

    /**
     * 按学期查询课表
     */
    @GetMapping("/semester")
    public Result<List<Schedule>> findBySemester(@RequestParam String semester,
                                                 @RequestParam String academicYear) {
        return Result.success(scheduleService.findBySemester(semester, academicYear));
    }

    @PostMapping
    public Result<?> add(@RequestBody Schedule schedule) {
        scheduleService.add(schedule);
        return Result.success("排课成功");
    }

    @PutMapping
    public Result<?> update(@RequestBody Schedule schedule) {
        scheduleService.update(schedule);
        return Result.success("更新排课成功");
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        scheduleService.delete(id);
        return Result.success("删除排课成功");
    }
}
