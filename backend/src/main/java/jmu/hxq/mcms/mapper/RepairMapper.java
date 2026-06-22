package jmu.hxq.mcms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import jmu.hxq.mcms.entity.Repair;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 报修单数据访问接口
 */
@Mapper
public interface RepairMapper extends BaseMapper<Repair> {

    /**
     * 根据报修人查询报修记录
     */
    @Select("SELECT r.*, c.room_no, e.equipment_name, a.name AS handler_name FROM repair r " +
            "LEFT JOIN classroom c ON r.classroom_id = c.id " +
            "LEFT JOIN equipment e ON r.equipment_id = e.id " +
            "LEFT JOIN admin a ON r.handler_id = a.id " +
            "WHERE r.reporter_type = #{reporterType} AND r.reporter_id = #{reporterId} " +
            "ORDER BY r.report_time DESC")
    List<Repair> findByReporter(String reporterType, Integer reporterId);

    /**
     * 查询待处理的报修单（管理员使用）
     */
    @Select("SELECT r.*, c.room_no, e.equipment_name FROM repair r " +
            "LEFT JOIN classroom c ON r.classroom_id = c.id " +
            "LEFT JOIN equipment e ON r.equipment_id = e.id " +
            "ORDER BY r.report_time DESC")
    List<Repair> findAllWithInfo();
}
