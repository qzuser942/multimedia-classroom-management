package jmu.hxq.mcms.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import jmu.hxq.mcms.entity.Equipment;

import java.util.List;

/**
 * 多媒体设备服务接口
 */
public interface EquipmentService {

    /** 分页查询 */
    IPage<Equipment> pageQuery(Integer pageNum, Integer pageSize, String keyword);

    /** 查询所有 */
    List<Equipment> listAll();

    /** 根据ID查询 */
    Equipment getById(Integer id);

    /** 新增 */
    boolean add(Equipment equipment);

    /** 更新 */
    boolean update(Equipment equipment);

    /** 删除 */
    boolean delete(Integer id);

    /** 根据教室查询设备 */
    List<Equipment> findByClassroomId(Integer classroomId);
}
