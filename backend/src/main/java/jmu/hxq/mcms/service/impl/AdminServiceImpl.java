package jmu.hxq.mcms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jmu.hxq.mcms.common.BusinessException;
import jmu.hxq.mcms.entity.Admin;
import jmu.hxq.mcms.mapper.AdminMapper;
import jmu.hxq.mcms.service.AdminService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * 管理员服务实现
 */
@Service
public class AdminServiceImpl implements AdminService {

    private static final Logger log = LoggerFactory.getLogger(AdminServiceImpl.class);

    @Autowired
    private AdminMapper adminMapper;

    @Override
    public IPage<Admin> pageQuery(Integer pageNum, Integer pageSize, String keyword) {
        LambdaQueryWrapper<Admin> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Admin::getName, keyword)
                    .or().like(Admin::getAdminNo, keyword)
                    .or().like(Admin::getPhone, keyword);
        }
        wrapper.orderByDesc(Admin::getId);
        return adminMapper.selectPage(new Page<>(pageNum, pageSize), wrapper);
    }

    @Override
    public List<Admin> listAll() {
        return adminMapper.selectList(null);
    }

    @Override
    public Admin getById(Integer id) {
        return adminMapper.selectById(id);
    }

    @Override
    public boolean add(Admin admin) {
        // 检查职工号是否已存在
        Admin exist = adminMapper.findByAdminNo(admin.getAdminNo());
        if (exist != null) {
            throw new BusinessException("职工号【" + admin.getAdminNo() + "】已存在");
        }
        if (admin.getPassword() == null) {
            admin.setPassword("123456"); // 默认密码
        }
        if (admin.getSuperAdmin() == null) {
            admin.setSuperAdmin(0);
        }
        if (admin.getStatus() == null) {
            admin.setStatus(1);
        }
        int rows = adminMapper.insert(admin);
        log.info("新增管理员: {}, 影响行数: {}", admin.getAdminNo(), rows);
        return rows > 0;
    }

    @Override
    public boolean update(Admin admin) {
        Admin old = adminMapper.selectById(admin.getId());
        if (old == null) {
            throw new BusinessException("管理员不存在");
        }
        // 如果修改了职工号，检查是否与其他记录冲突
        if (StringUtils.hasText(admin.getAdminNo()) && !admin.getAdminNo().equals(old.getAdminNo())) {
            Admin exist = adminMapper.findByAdminNo(admin.getAdminNo());
            if (exist != null) {
                throw new BusinessException("职工号【" + admin.getAdminNo() + "】已被使用");
            }
        }
        // 不通过此方法修改密码
        admin.setPassword(null);
        int rows = adminMapper.updateById(admin);
        log.info("更新管理员: {}, 影响行数: {}", admin.getId(), rows);
        return rows > 0;
    }

    @Override
    public boolean delete(Integer id) {
        Admin admin = adminMapper.selectById(id);
        if (admin == null) {
            throw new BusinessException("管理员不存在");
        }
        if (admin.getSuperAdmin() == 1) {
            throw new BusinessException("超级管理员不能被删除");
        }
        int rows = adminMapper.deleteById(id);
        log.info("删除管理员: {}, 影响行数: {}", id, rows);
        return rows > 0;
    }

    @Override
    public boolean updatePassword(Integer id, String oldPassword, String newPassword) {
        Admin admin = adminMapper.selectById(id);
        if (admin == null) {
            throw new BusinessException("管理员不存在");
        }
        if (!admin.getPassword().equals(oldPassword)) {
            throw new BusinessException("旧密码错误");
        }
        admin.setPassword(newPassword);
        int rows = adminMapper.updateById(admin);
        log.info("管理员修改密码: {}, 影响行数: {}", id, rows);
        return rows > 0;
    }
}
