package jmu.hxq.mcms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import jmu.hxq.mcms.entity.Equipment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 多媒体设备数据访问接口
 */
@Mapper
public interface EquipmentMapper extends BaseMapper<Equipment> {

    /**
     * 根据教室ID查询设备列表
     */
    @Select("SELECT * FROM equipment WHERE classroom_id = #{classroomId}")
    List<Equipment> findByClassroomId(Integer classroomId);

    /**
     * 查询故障设备列表
     */
    @Select("SELECT * FROM equipment WHERE status = '故障报修中'")
    List<Equipment> findFaultyEquipments();
}
