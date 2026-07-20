package com.young.filter;

import com.young.JwtUtils;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.IOException;

@Slf4j
//@WebFilter(urlPatterns = "/*")
public class TokenFilter implements Filter {

    @Autowired
    private JwtUtils jwtUtils;

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException
        {

        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        //获取请求路径，放行login
        String path = request.getRequestURI();
        if (path.contains("/login")) {
            log.info("放行登录请求");
            filterChain.doFilter(servletRequest, servletResponse);
            return;
        }

        //获取请求头token
        String token = request.getHeader("token");
        //判断是否有token
        if (token == null || token.isEmpty()) {
            log.info("令牌为空，响应401");
            //返回响应码401
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        //解析token
        try {
            jwtUtils.parseToken(token);
        } catch (Exception e) {
            log.info("令牌解析异常，响应401");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        //放行
        log.info("令牌解析成功，放行请求");
        filterChain.doFilter(servletRequest, servletResponse);
        }
}
