package jmu.hxq.mcms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import jmu.hxq.mcms.entity.Teacher;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

/**
 * 任课教师数据访问接口
 */
@Mapper
public interface TeacherMapper extends BaseMapper<Teacher> {

    /**
     * 根据职工号查询教师
     */
    @Select("SELECT * FROM teacher WHERE teacher_no = #{teacherNo} AND status = 1")
    Teacher findByTeacherNo(String teacherNo);
}
