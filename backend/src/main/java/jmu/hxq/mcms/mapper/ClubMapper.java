package jmu.hxq.mcms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import jmu.hxq.mcms.entity.Club;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

/**
 * 学生社团数据访问接口
 */
@Mapper
public interface ClubMapper extends BaseMapper<Club> {

    /**
     * 根据社团编号查询社团
     */
    @Select("SELECT * FROM club WHERE club_no = #{clubNo} AND status = 1")
    Club findByClubNo(String clubNo);
}
