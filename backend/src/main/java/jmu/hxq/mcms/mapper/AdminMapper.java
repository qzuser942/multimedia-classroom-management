package jmu.hxq.mcms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import jmu.hxq.mcms.entity.Admin;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

/**
 * 管理员数据访问接口
 */
@Mapper
public interface AdminMapper extends BaseMapper<Admin> {

    /**
     * 根据职工号查询管理员
     */
    @Select("SELECT * FROM admin WHERE admin_no = #{adminNo} AND status = 1")
    Admin findByAdminNo(String adminNo);
}
