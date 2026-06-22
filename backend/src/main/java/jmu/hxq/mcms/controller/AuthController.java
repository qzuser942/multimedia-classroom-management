package jmu.hxq.mcms.controller;

import jmu.hxq.mcms.common.Result;
import jmu.hxq.mcms.dto.LoginDTO;
import jmu.hxq.mcms.dto.LoginResultDTO;
import jmu.hxq.mcms.service.AuthService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * 认证控制器——处理登录请求
 */
@RestController
@RequestMapping("/auth")
public class AuthController {

    private static final Logger log = LoggerFactory.getLogger(AuthController.class);

    @Autowired
    private AuthService authService;

    /**
     * 用户登录
     * @param loginDTO 登录信息（用户名、密码、用户类型）
     * @return 登录结果（含JWT令牌）
     */
    @PostMapping("/login")
    public Result<LoginResultDTO> login(@Valid @RequestBody LoginDTO loginDTO) {
        log.info("登录请求: 用户名={}, 类型={}", loginDTO.getUsername(), loginDTO.getUserType());
        LoginResultDTO result = authService.login(
                loginDTO.getUsername(),
                loginDTO.getPassword(),
                loginDTO.getUserType()
        );
        return Result.success("登录成功", result);
    }
}
