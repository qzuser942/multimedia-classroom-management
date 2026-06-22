package jmu.hxq.mcms.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import jmu.hxq.mcms.entity.Application;

import java.util.List;

/**
 * 临时使用申请服务接口
 */
public interface ApplicationService {

    /** 分页查询 */
    IPage<Application> pageQuery(Integer pageNum, Integer pageSize, String keyword);

    /** 根据ID查询 */
    Application getById(Integer id);

    /** 新增申请（含冲突检测） */
    boolean add(Application application);

    /** 审核申请 */
    boolean audit(Integer id, String status, String comment);

    /** 根据申请人查询 */
    List<Application> findByApplicant(String applicantType, Integer applicantId);

    /** 查询待审核申请 */
    List<Application> findPending();
}
