package jmu.hxq.mcms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jmu.hxq.mcms.common.BusinessException;
import jmu.hxq.mcms.entity.StudentClass;
import jmu.hxq.mcms.mapper.StudentClassMapper;
import jmu.hxq.mcms.service.StudentClassService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * 学生班级服务实现
 */
@Service
public class StudentClassServiceImpl implements StudentClassService {

    private static final Logger log = LoggerFactory.getLogger(StudentClassServiceImpl.class);

    @Autowired
    private StudentClassMapper studentClassMapper;

    @Override
    public IPage<StudentClass> pageQuery(Integer pageNum, Integer pageSize, String keyword) {
        LambdaQueryWrapper<StudentClass> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(StudentClass::getClassNo, keyword)
                    .or().like(StudentClass::getDepartment, keyword)
                    .or().like(StudentClass::getMonitor, keyword);
        }
        wrapper.orderByDesc(StudentClass::getId);
        return studentClassMapper.selectPage(new Page<>(pageNum, pageSize), wrapper);
    }

    @Override
    public List<StudentClass> listAll() {
        return studentClassMapper.selectList(null);
    }

    @Override
    public StudentClass getById(Integer id) {
        return studentClassMapper.selectById(id);
    }

    @Override
    public boolean add(StudentClass studentClass) {
        StudentClass exist = studentClassMapper.findByClassNo(studentClass.getClassNo());
        if (exist != null) {
            throw new BusinessException("班级编号【" + studentClass.getClassNo() + "】已存在");
        }
        if (studentClass.getPassword() == null) {
            studentClass.setPassword("123456");
        }
        if (studentClass.getStatus() == null) {
            studentClass.setStatus(1);
        }
        int rows = studentClassMapper.insert(studentClass);
        log.info("新增班级: {}, 影响行数: {}", studentClass.getClassNo(), rows);
        return rows > 0;
    }

    @Override
    public boolean update(StudentClass studentClass) {
        StudentClass old = studentClassMapper.selectById(studentClass.getId());
        if (old == null) {
            throw new BusinessException("班级不存在");
        }
        if (StringUtils.hasText(studentClass.getClassNo()) && !studentClass.getClassNo().equals(old.getClassNo())) {
            StudentClass exist = studentClassMapper.findByClassNo(studentClass.getClassNo());
            if (exist != null) {
                throw new BusinessException("班级编号【" + studentClass.getClassNo() + "】已被使用");
            }
        }
        studentClass.setPassword(null);
        int rows = studentClassMapper.updateById(studentClass);
        log.info("更新班级: {}, 影响行数: {}", studentClass.getId(), rows);
        return rows > 0;
    }

    @Override
    public boolean delete(Integer id) {
        StudentClass studentClass = studentClassMapper.selectById(id);
        if (studentClass == null) {
            throw new BusinessException("班级不存在");
        }
        int rows = studentClassMapper.deleteById(id);
        log.info("删除班级: {}, 影响行数: {}", id, rows);
        return rows > 0;
    }

    @Override
    public boolean updatePassword(Integer id, String oldPassword, String newPassword) {
        StudentClass studentClass = studentClassMapper.selectById(id);
        if (studentClass == null) {
            throw new BusinessException("班级不存在");
        }
        if (!studentClass.getPassword().equals(oldPassword)) {
            throw new BusinessException("旧密码错误");
        }
        studentClass.setPassword(newPassword);
        int rows = studentClassMapper.updateById(studentClass);
        log.info("班级修改密码: {}, 影响行数: {}", id, rows);
        return rows > 0;
    }
}
