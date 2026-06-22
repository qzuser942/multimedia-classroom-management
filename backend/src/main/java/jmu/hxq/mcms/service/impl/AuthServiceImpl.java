package jmu.hxq.mcms.service.impl;

import jmu.hxq.mcms.common.BusinessException;
import jmu.hxq.mcms.common.JwtUtil;
import jmu.hxq.mcms.dto.LoginResultDTO;
import jmu.hxq.mcms.entity.*;
import jmu.hxq.mcms.mapper.*;
import jmu.hxq.mcms.service.AuthService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 认证服务实现
 */
@Service
public class AuthServiceImpl implements AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthServiceImpl.class);

    @Autowired
    private AdminMapper adminMapper;

    @Autowired
    private TeacherMapper teacherMapper;

    @Autowired
    private ClubMapper clubMapper;

    @Autowired
    private StudentClassMapper studentClassMapper;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public LoginResultDTO login(String username, String password, String userType) {
        if (!StringUtils.hasText(username) || !StringUtils.hasText(password) || !StringUtils.hasText(userType)) {
            throw new BusinessException("用户名、密码和用户类型不能为空");
        }

        log.info("用户登录 - 用户名: {}, 类型: {}", username, userType);

        Integer userId;
        String realName;

        switch (userType) {
            case "admin": {
                Admin admin = adminMapper.findByAdminNo(username);
                if (admin == null) {
                    throw new BusinessException("管理员账号不存在");
                }
                if (!admin.getPassword().equals(password)) {
                    throw new BusinessException("密码错误");
                }
                if (admin.getStatus() == 0) {
                    throw new BusinessException("该账号已被禁用，请联系超级管理员");
                }
                userId = admin.getId();
                realName = admin.getName();
                break;
            }
            case "teacher": {
                Teacher teacher = teacherMapper.findByTeacherNo(username);
                if (teacher == null) {
                    throw new BusinessException("教师账号不存在");
                }
                if (!teacher.getPassword().equals(password)) {
                    throw new BusinessException("密码错误");
                }
                if (teacher.getStatus() == 0) {
                    throw new BusinessException("该账号已被禁用");
                }
                userId = teacher.getId();
                realName = teacher.getName();
                break;
            }
            case "club": {
                Club club = clubMapper.findByClubNo(username);
                if (club == null) {
                    throw new BusinessException("社团账号不存在");
                }
                if (!club.getPassword().equals(password)) {
                    throw new BusinessException("密码错误");
                }
                if (club.getStatus() == 0) {
                    throw new BusinessException("该账号已被禁用");
                }
                userId = club.getId();
                realName = club.getClubName();
                break;
            }
            case "class": {
                StudentClass studentClass = studentClassMapper.findByClassNo(username);
                if (studentClass == null) {
                    throw new BusinessException("班级账号不存在");
                }
                if (!studentClass.getPassword().equals(password)) {
                    throw new BusinessException("密码错误");
                }
                if (studentClass.getStatus() == 0) {
                    throw new BusinessException("该账号已被禁用");
                }
                userId = studentClass.getId();
                realName = studentClass.getClassNo();
                break;
            }
            default:
                throw new BusinessException("无效的用户类型");
        }

        // 生成JWT令牌
        String token = jwtUtil.generateToken(userId, userType, username);
        log.info("登录成功 - 用户: {}, 类型: {}", username, userType);

        return new LoginResultDTO(token, userId, userType, username, realName);
    }
}
