package jmu.hxq.mcms.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import jmu.hxq.mcms.entity.StudentClass;

import java.util.List;

/**
 * 学生班级服务接口
 */
public interface StudentClassService {

    /** 分页查询 */
    IPage<StudentClass> pageQuery(Integer pageNum, Integer pageSize, String keyword);

    /** 查询所有 */
    List<StudentClass> listAll();

    /** 根据ID查询 */
    StudentClass getById(Integer id);

    /** 新增 */
    boolean add(StudentClass studentClass);

    /** 更新 */
    boolean update(StudentClass studentClass);

    /** 删除 */
    boolean delete(Integer id);

    /** 修改密码 */
    boolean updatePassword(Integer id, String oldPassword, String newPassword);
}
