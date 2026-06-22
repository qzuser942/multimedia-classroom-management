package jmu.hxq.mcms.controller;

import jmu.hxq.mcms.common.Result;
import jmu.hxq.mcms.entity.*;
import jmu.hxq.mcms.mapper.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 仪表盘控制器——提供ECharts图表数据
 */
@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    @Autowired
    private ClassroomMapper classroomMapper;

    @Autowired
    private EquipmentMapper equipmentMapper;

    @Autowired
    private ScheduleMapper scheduleMapper;

    @Autowired
    private ApplicationMapper applicationMapper;

    @Autowired
    private RepairMapper repairMapper;

    @Autowired
    private TeacherMapper teacherMapper;

    @Autowired
    private ClubMapper clubMapper;

    @Autowired
    private StudentClassMapper studentClassMapper;

    @Autowired
    private AdminMapper adminMapper;

    /**
     * 获取统计数据
     */
    @GetMapping("/stats")
    public Result<Map<String, Object>> stats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("classroomCount", classroomMapper.selectCount(null));
        stats.put("equipmentCount", equipmentMapper.selectCount(null));
        stats.put("teacherCount", teacherMapper.selectCount(null));
        stats.put("clubCount", clubMapper.selectCount(null));
        stats.put("classCount", studentClassMapper.selectCount(null));
        stats.put("scheduleCount", scheduleMapper.selectCount(null));
        stats.put("pendingAppCount", applicationMapper.selectCount(
                new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<Application>()
                        .eq(Application::getStatus, "待审核")));
        stats.put("pendingRepairCount", repairMapper.selectCount(
                new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<Repair>()
                        .eq(Repair::getStatus, "待处理")));
        return Result.success(stats);
    }

    /**
     * 教室使用情况分布
     */
    @GetMapping("/classroomStatus")
    public Result<List<Map<String, Object>>> classroomStatus() {
        List<Classroom> classrooms = classroomMapper.selectList(null);
        Map<String, Long> statusMap = classrooms.stream()
                .collect(Collectors.groupingBy(Classroom::getStatus, Collectors.counting()));
        List<Map<String, Object>> result = statusMap.entrySet().stream()
                .map(entry -> {
                    Map<String, Object> item = new HashMap<>();
                    item.put("name", entry.getKey());
                    item.put("value", entry.getValue());
                    return item;
                })
                .collect(Collectors.toList());
        return Result.success(result);
    }

    /**
     * 设备状态分布
     */
    @GetMapping("/equipmentStatus")
    public Result<List<Map<String, Object>>> equipmentStatus() {
        List<Equipment> equipments = equipmentMapper.selectList(null);
        Map<String, Long> statusMap = equipments.stream()
                .collect(Collectors.groupingBy(Equipment::getStatus, Collectors.counting()));
        List<Map<String, Object>> result = statusMap.entrySet().stream()
                .map(entry -> {
                    Map<String, Object> item = new HashMap<>();
                    item.put("name", entry.getKey());
                    item.put("value", entry.getValue());
                    return item;
                })
                .collect(Collectors.toList());
        return Result.success(result);
    }

    /**
     * 每日课表分布（一周）
     */
    @GetMapping("/weeklySchedule")
    public Result<Map<String, Object>> weeklySchedule() {
        List<Schedule> schedules = scheduleMapper.selectList(null);
        String[] dayNames = {"", "周一", "周二", "周三", "周四", "周五", "周六", "周日"};
        Map<Integer, Long> dayCount = schedules.stream()
                .collect(Collectors.groupingBy(Schedule::getDayOfWeek, Collectors.counting()));

        List<String> categories = java.util.Arrays.asList("周一", "周二", "周三", "周四", "周五", "周六", "周日");
        List<Long> data = java.util.Arrays.asList(1, 2, 3, 4, 5, 6, 7).stream()
                .map(d -> dayCount.getOrDefault(d, 0L))
                .collect(Collectors.toList());

        Map<String, Object> chart = new HashMap<>();
        chart.put("categories", categories);
        chart.put("data", data);
        return Result.success(chart);
    }

    /**
     * 申请状态分布
     */
    @GetMapping("/applicationStatus")
    public Result<List<Map<String, Object>>> applicationStatus() {
        List<Application> apps = applicationMapper.selectList(null);
        Map<String, Long> statusMap = apps.stream()
                .collect(Collectors.groupingBy(Application::getStatus, Collectors.counting()));
        List<Map<String, Object>> result = statusMap.entrySet().stream()
                .map(entry -> {
                    Map<String, Object> item = new HashMap<>();
                    item.put("name", entry.getKey());
                    item.put("value", entry.getValue());
                    return item;
                })
                .collect(Collectors.toList());
        return Result.success(result);
    }
}
