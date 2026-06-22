package jmu.hxq.mcms.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import jmu.hxq.mcms.entity.Repair;

import java.util.List;

/**
 * 报修单服务接口
 */
public interface RepairService {

    /** 分页查询 */
    IPage<Repair> pageQuery(Integer pageNum, Integer pageSize, String keyword);

    /** 根据ID查询 */
    Repair getById(Integer id);

    /** 新增报修 */
    boolean add(Repair repair);

    /** 处理报修（管理员操作） */
    boolean handle(Integer id, String status, String repairDesc, Integer handlerId);

    /** 根据报修人查询 */
    List<Repair> findByReporter(String reporterType, Integer reporterId);

    /** 查询全部（含关联信息） */
    List<Repair> findAllWithInfo();
}
