package jmu.hxq.mcms.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import jmu.hxq.mcms.entity.Club;

import java.util.List;

/**
 * 学生社团服务接口
 */
public interface ClubService {

    /** 分页查询 */
    IPage<Club> pageQuery(Integer pageNum, Integer pageSize, String keyword);

    /** 查询所有 */
    List<Club> listAll();

    /** 根据ID查询 */
    Club getById(Integer id);

    /** 新增 */
    boolean add(Club club);

    /** 更新 */
    boolean update(Club club);

    /** 删除 */
    boolean delete(Integer id);

    /** 修改密码 */
    boolean updatePassword(Integer id, String oldPassword, String newPassword);
}
