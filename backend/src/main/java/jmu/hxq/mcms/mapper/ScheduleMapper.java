package jmu.hxq.mcms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import jmu.hxq.mcms.entity.Schedule;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 课表数据访问接口
 */
@Mapper
public interface ScheduleMapper extends BaseMapper<Schedule> {

    /**
     * 根据教室ID查询课表
     */
    @Select("SELECT s.*, t.name AS teacher_name, c.room_no FROM schedule s " +
            "LEFT JOIN teacher t ON s.teacher_id = t.id " +
            "LEFT JOIN classroom c ON s.classroom_id = c.id " +
            "WHERE s.classroom_id = #{classroomId} ORDER BY s.day_of_week, s.time_slot")
    List<Schedule> findByClassroomId(Integer classroomId);

    /**
     * 根据教师ID查询课表
     */
    @Select("SELECT s.*, t.name AS teacher_name, c.room_no FROM schedule s " +
            "LEFT JOIN teacher t ON s.teacher_id = t.id " +
            "LEFT JOIN classroom c ON s.classroom_id = c.id " +
            "WHERE s.teacher_id = #{teacherId} ORDER BY s.day_of_week, s.time_slot")
    List<Schedule> findByTeacherId(Integer teacherId);

    /**
     * 查询某学期全部课表
     */
    @Select("SELECT s.*, t.name AS teacher_name, c.room_no FROM schedule s " +
            "LEFT JOIN teacher t ON s.teacher_id = t.id " +
            "LEFT JOIN classroom c ON s.classroom_id = c.id " +
            "WHERE s.semester = #{semester} AND s.academic_year = #{academicYear} " +
            "ORDER BY s.day_of_week, s.time_slot")
    List<Schedule> findBySemester(String semester, String academicYear);

    /**
     * 检查教室在指定时间段是否已被排课
     */
    @Select("SELECT COUNT(*) FROM schedule WHERE classroom_id = #{classroomId} " +
            "AND day_of_week = #{dayOfWeek} AND time_slot = #{timeSlot}")
    int countByClassroomAndTime(Integer classroomId, Integer dayOfWeek, String timeSlot);
}
