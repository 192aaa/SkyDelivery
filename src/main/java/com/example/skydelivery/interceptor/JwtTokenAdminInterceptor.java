
package com.example.skydelivery.interceptor;

import com.example.skydelivery.context.BaseContext;
import com.example.skydelivery.properties.JwtProperties;
import com.example.skydelivery.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

@Slf4j
@Component
public class JwtTokenAdminInterceptor implements HandlerInterceptor {

    @Autowired
    private JwtProperties jwtProperties;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if (!(handler instanceof HandlerMethod)) {
            return true;
        }

        String token = request.getHeader(jwtProperties.getAdminTokenName());

        try {
            Claims claims = JwtUtil.parseJWT(
                    JwtUtil.getSecretKey(jwtProperties.getAdminSecretKey()),
                    token
            );
            Long empId = Long.valueOf(claims.get("empId").toString());
            BaseContext.setCurrentId(empId);
            log.debug("设置员工ID到线程局部变量：{}", empId);
            return true;
        } catch (Exception e) {
            log.error("JWT验证失败：{}", e.getMessage());
            response.setStatus(401);
            return false;
        }
    }
}
