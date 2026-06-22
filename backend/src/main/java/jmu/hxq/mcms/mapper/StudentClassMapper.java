package jmu.hxq.mcms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import jmu.hxq.mcms.entity.StudentClass;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

/**
 * 学生班级数据访问接口
 */
@Mapper
public interface StudentClassMapper extends BaseMapper<StudentClass> {

    /**
     * 根据班级编号查询班级
     */
    @Select("SELECT * FROM student_class WHERE class_no = #{classNo} AND status = 1")
    StudentClass findByClassNo(String classNo);
}
