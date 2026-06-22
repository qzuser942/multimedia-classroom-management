package jmu.hxq.mcms.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import jmu.hxq.mcms.entity.Teacher;

import java.util.List;

/**
 * 任课教师服务接口
 */
public interface TeacherService {

    /** 分页查询 */
    IPage<Teacher> pageQuery(Integer pageNum, Integer pageSize, String keyword);

    /** 查询所有 */
    List<Teacher> listAll();

    /** 根据ID查询 */
    Teacher getById(Integer id);

    /** 新增 */
    boolean add(Teacher teacher);

    /** 更新 */
    boolean update(Teacher teacher);

    /** 删除 */
    boolean delete(Integer id);

    /** 修改密码 */
    boolean updatePassword(Integer id, String oldPassword, String newPassword);
}
