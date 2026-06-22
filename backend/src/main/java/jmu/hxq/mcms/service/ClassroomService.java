package jmu.hxq.mcms.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import jmu.hxq.mcms.entity.Classroom;

import java.util.List;

/**
 * 教室服务接口
 */
public interface ClassroomService {

    /** 分页查询 */
    IPage<Classroom> pageQuery(Integer pageNum, Integer pageSize, String keyword);

    /** 查询所有 */
    List<Classroom> listAll();

    /** 根据ID查询 */
    Classroom getById(Integer id);

    /** 新增 */
    boolean add(Classroom classroom);

    /** 更新 */
    boolean update(Classroom classroom);

    /** 删除 */
    boolean delete(Integer id);

    /** 查询空闲教室 */
    List<Classroom> findAvailable(Integer dayOfWeek, String timeSlot);

    /** Excel导入教室 */
    String importExcel(String filePath);

    /** Excel导出教室 */
    String exportExcel(List<Classroom> classrooms);
}
