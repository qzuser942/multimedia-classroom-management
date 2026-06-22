package jmu.hxq.mcms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jmu.hxq.mcms.common.BusinessException;
import jmu.hxq.mcms.entity.Teacher;
import jmu.hxq.mcms.mapper.TeacherMapper;
import jmu.hxq.mcms.service.TeacherService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * 任课教师服务实现
 */
@Service
public class TeacherServiceImpl implements TeacherService {

    private static final Logger log = LoggerFactory.getLogger(TeacherServiceImpl.class);

    @Autowired
    private TeacherMapper teacherMapper;

    @Override
    public IPage<Teacher> pageQuery(Integer pageNum, Integer pageSize, String keyword) {
        LambdaQueryWrapper<Teacher> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Teacher::getName, keyword)
                    .or().like(Teacher::getTeacherNo, keyword)
                    .or().like(Teacher::getDepartment, keyword);
        }
        wrapper.orderByDesc(Teacher::getId);
        return teacherMapper.selectPage(new Page<>(pageNum, pageSize), wrapper);
    }

    @Override
    public List<Teacher> listAll() {
        return teacherMapper.selectList(null);
    }

    @Override
    public Teacher getById(Integer id) {
        return teacherMapper.selectById(id);
    }

    @Override
    public boolean add(Teacher teacher) {
        Teacher exist = teacherMapper.findByTeacherNo(teacher.getTeacherNo());
        if (exist != null) {
            throw new BusinessException("职工号【" + teacher.getTeacherNo() + "】已存在");
        }
        if (teacher.getPassword() == null) {
            teacher.setPassword("123456");
        }
        if (teacher.getStatus() == null) {
            teacher.setStatus(1);
        }
        int rows = teacherMapper.insert(teacher);
        log.info("新增教师: {}, 影响行数: {}", teacher.getTeacherNo(), rows);
        return rows > 0;
    }

    @Override
    public boolean update(Teacher teacher) {
        Teacher old = teacherMapper.selectById(teacher.getId());
        if (old == null) {
            throw new BusinessException("教师不存在");
        }
        if (StringUtils.hasText(teacher.getTeacherNo()) && !teacher.getTeacherNo().equals(old.getTeacherNo())) {
            Teacher exist = teacherMapper.findByTeacherNo(teacher.getTeacherNo());
            if (exist != null) {
                throw new BusinessException("职工号【" + teacher.getTeacherNo() + "】已被使用");
            }
        }
        teacher.setPassword(null);
        int rows = teacherMapper.updateById(teacher);
        log.info("更新教师: {}, 影响行数: {}", teacher.getId(), rows);
        return rows > 0;
    }

    @Override
    public boolean delete(Integer id) {
        Teacher teacher = teacherMapper.selectById(id);
        if (teacher == null) {
            throw new BusinessException("教师不存在");
        }
        int rows = teacherMapper.deleteById(id);
        log.info("删除教师: {}, 影响行数: {}", id, rows);
        return rows > 0;
    }

    @Override
    public boolean updatePassword(Integer id, String oldPassword, String newPassword) {
        Teacher teacher = teacherMapper.selectById(id);
        if (teacher == null) {
            throw new BusinessException("教师不存在");
        }
        if (!teacher.getPassword().equals(oldPassword)) {
            throw new BusinessException("旧密码错误");
        }
        teacher.setPassword(newPassword);
        int rows = teacherMapper.updateById(teacher);
        log.info("教师修改密码: {}, 影响行数: {}", id, rows);
        return rows > 0;
    }
}
