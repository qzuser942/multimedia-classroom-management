package jmu.hxq.mcms.interceptor;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.Claims;
import jmu.hxq.mcms.common.JwtUtil;
import jmu.hxq.mcms.common.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * JWT 认证拦截器——校验请求令牌
 */
@Component
public class JwtAuthInterceptor implements HandlerInterceptor {

    @Autowired
    private JwtUtil jwtUtil;

    private static final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 放行 OPTIONS 预检请求
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        // 获取请求头中的令牌
        String token = request.getHeader("Authorization");

        // 如果请求头中没有，尝试从参数获取
        if (!StringUtils.hasText(token)) {
            token = request.getParameter("token");
        }

        // 去除 Bearer 前缀
        if (StringUtils.hasText(token) && token.startsWith("Bearer ")) {
            token = token.substring(7);
        }

        // 校验令牌
        if (!StringUtils.hasText(token)) {
            writeUnauthorized(response, "缺少认证令牌，请先登录");
            return false;
        }

        try {
            Claims claims = jwtUtil.parseToken(token);
            // 将用户信息存入请求属性，供后续使用
            request.setAttribute("userId", claims.get("userId"));
            request.setAttribute("userType", claims.get("userType"));
            request.setAttribute("username", claims.get("username"));
            return true;
        } catch (io.jsonwebtoken.ExpiredJwtException e) {
            writeUnauthorized(response, "令牌已过期，请重新登录");
            return false;
        } catch (Exception e) {
            writeUnauthorized(response, "无效的认证令牌");
            return false;
        }
    }

    /**
     * 返回未授权响应
     */
    private void writeUnauthorized(HttpServletResponse response, String msg) throws IOException {
        response.setContentType("application/json;charset=UTF-8");
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        Result<?> result = Result.unauthorized(msg);
        response.getWriter().write(objectMapper.writeValueAsString(result));
    }
}
