package jmu.hxq.mcms.service;

import jmu.hxq.mcms.dto.LoginResultDTO;

/**
 * 认证服务接口
 */
public interface AuthService {

    /**
     * 用户登录
     * @param username 用户名
     * @param password 密码
     * @param userType 用户类型(admin/teacher/club/class)
     * @return 登录结果（含JWT令牌）
     */
    LoginResultDTO login(String username, String password, String userType);
}
