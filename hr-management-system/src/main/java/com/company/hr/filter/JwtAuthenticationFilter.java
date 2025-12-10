package com.company.hr.filter;

import com.company.hr.utils.JwtUtil;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        // 获取请求头中的token
        String token = request.getHeader("Authorization");

        // 验证token
        if (token != null && JwtUtil.validateToken(token)) {
            // 从token中获取用户信息
            String employeeId = JwtUtil.getEmployeeId(token);
            Integer authority = JwtUtil.getAuthority(token);

            if (employeeId != null) {
                // 这里可以设置用户信息到SecurityContext
                // 暂时先不做权限验证，让所有请求通过
            }
        }

        // 继续过滤器链
        filterChain.doFilter(request, response);
    }
}