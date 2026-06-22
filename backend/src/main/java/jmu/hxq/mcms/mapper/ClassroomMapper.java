package jmu.hxq.mcms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import jmu.hxq.mcms.entity.Classroom;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 教室数据访问接口
 */
@Mapper
public interface ClassroomMapper extends BaseMapper<Classroom> {

    /**
     * 查询空闲教室（未被排课占用且状态可用）
     */
    @Select("SELECT * FROM classroom WHERE status = '可用' AND id NOT IN " +
            "(SELECT DISTINCT classroom_id FROM schedule WHERE day_of_week = #{dayOfWeek} AND time_slot = #{timeSlot})")
    List<Classroom> findAvailableRooms(Integer dayOfWeek, String timeSlot);

    /**
     * 根据教室编号查询
     */
    @Select("SELECT * FROM classroom WHERE room_no = #{roomNo}")
    Classroom findByRoomNo(String roomNo);
}
