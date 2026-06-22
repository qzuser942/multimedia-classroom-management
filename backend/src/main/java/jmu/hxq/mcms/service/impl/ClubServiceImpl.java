package jmu.hxq.mcms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jmu.hxq.mcms.common.BusinessException;
import jmu.hxq.mcms.entity.Club;
import jmu.hxq.mcms.mapper.ClubMapper;
import jmu.hxq.mcms.service.ClubService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * 学生社团服务实现
 */
@Service
public class ClubServiceImpl implements ClubService {

    private static final Logger log = LoggerFactory.getLogger(ClubServiceImpl.class);

    @Autowired
    private ClubMapper clubMapper;

    @Override
    public IPage<Club> pageQuery(Integer pageNum, Integer pageSize, String keyword) {
        LambdaQueryWrapper<Club> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Club::getClubName, keyword)
                    .or().like(Club::getClubNo, keyword)
                    .or().like(Club::getLeader, keyword);
        }
        wrapper.orderByDesc(Club::getId);
        return clubMapper.selectPage(new Page<>(pageNum, pageSize), wrapper);
    }

    @Override
    public List<Club> listAll() {
        return clubMapper.selectList(null);
    }

    @Override
    public Club getById(Integer id) {
        return clubMapper.selectById(id);
    }

    @Override
    public boolean add(Club club) {
        Club exist = clubMapper.findByClubNo(club.getClubNo());
        if (exist != null) {
            throw new BusinessException("社团编号【" + club.getClubNo() + "】已存在");
        }
        if (club.getPassword() == null) {
            club.setPassword("123456");
        }
        if (club.getStatus() == null) {
            club.setStatus(1);
        }
        int rows = clubMapper.insert(club);
        log.info("新增社团: {}, 影响行数: {}", club.getClubNo(), rows);
        return rows > 0;
    }

    @Override
    public boolean update(Club club) {
        Club old = clubMapper.selectById(club.getId());
        if (old == null) {
            throw new BusinessException("社团不存在");
        }
        if (StringUtils.hasText(club.getClubNo()) && !club.getClubNo().equals(old.getClubNo())) {
            Club exist = clubMapper.findByClubNo(club.getClubNo());
            if (exist != null) {
                throw new BusinessException("社团编号【" + club.getClubNo() + "】已被使用");
            }
        }
        club.setPassword(null);
        int rows = clubMapper.updateById(club);
        log.info("更新社团: {}, 影响行数: {}", club.getId(), rows);
        return rows > 0;
    }

    @Override
    public boolean delete(Integer id) {
        Club club = clubMapper.selectById(id);
        if (club == null) {
            throw new BusinessException("社团不存在");
        }
        int rows = clubMapper.deleteById(id);
        log.info("删除社团: {}, 影响行数: {}", id, rows);
        return rows > 0;
    }

    @Override
    public boolean updatePassword(Integer id, String oldPassword, String newPassword) {
        Club club = clubMapper.selectById(id);
        if (club == null) {
            throw new BusinessException("社团不存在");
        }
        if (!club.getPassword().equals(oldPassword)) {
            throw new BusinessException("旧密码错误");
        }
        club.setPassword(newPassword);
        int rows = clubMapper.updateById(club);
        log.info("社团修改密码: {}, 影响行数: {}", id, rows);
        return rows > 0;
    }
}
