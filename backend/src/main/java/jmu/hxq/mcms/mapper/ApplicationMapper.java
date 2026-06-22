package jmu.hxq.mcms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import jmu.hxq.mcms.entity.Application;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 临时使用申请数据访问接口
 */
@Mapper
public interface ApplicationMapper extends BaseMapper<Application> {

    /**
     * 根据申请主体查询申请记录
     */
    @Select("SELECT a.*, c.room_no FROM application a " +
            "LEFT JOIN classroom c ON a.classroom_id = c.id " +
            "WHERE a.applicant_type = #{applicantType} AND a.applicant_id = #{applicantId} " +
            "ORDER BY a.create_time DESC")
    List<Application> findByApplicant(String applicantType, Integer applicantId);

    /**
     * 查询待审核的申请
     */
    @Select("SELECT a.*, c.room_no FROM application a " +
            "LEFT JOIN classroom c ON a.classroom_id = c.id " +
            "WHERE a.status = '待审核' ORDER BY a.create_time DESC")
    List<Application> findPendingApplications();

    /**
     * 检查教室在指定时间段是否已有申请
     */
    @Select("SELECT COUNT(*) FROM application WHERE classroom_id = #{classroomId} " +
            "AND week = #{week} AND day_of_week = #{dayOfWeek} AND time_slot = #{timeSlot} " +
            "AND status IN ('待审核', '已批准')")
    int countByClassroomAndTime(Integer classroomId, Integer week, Integer dayOfWeek, String timeSlot);
}
