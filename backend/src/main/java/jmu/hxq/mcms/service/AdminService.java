package jmu.hxq.mcms.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import jmu.hxq.mcms.entity.Admin;

import java.util.List;

/**
 * 管理员服务接口
 */
public interface AdminService {

    /** 分页查询管理员 */
    IPage<Admin> pageQuery(Integer pageNum, Integer pageSize, String keyword);

    /** 查询所有管理员 */
    List<Admin> listAll();

    /** 根据ID查询 */
    Admin getById(Integer id);

    /** 新增管理员 */
    boolean add(Admin admin);

    /** 更新管理员 */
    boolean update(Admin admin);

    /** 删除管理员 */
    boolean delete(Integer id);

    /** 修改密码 */
    boolean updatePassword(Integer id, String oldPassword, String newPassword);
}
