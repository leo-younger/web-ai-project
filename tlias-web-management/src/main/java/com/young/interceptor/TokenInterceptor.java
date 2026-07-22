package com.young.interceptor;

import com.young.JwtUtils;
import com.young.utils.ThreadLocalUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * Token拦截器
 *
 * @author Young
 */
@Slf4j
@Component
public class TokenInterceptor implements HandlerInterceptor {
    @Autowired
    private JwtUtils jwtUtils;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception
        {
        //获取请求路径，放行login
        String path = request.getRequestURI();

        if (path.contains("/login")) {
            log.info("放行登录请求");
            return true;
        }

        //获取请求头token
        String token = request.getHeader("token");
        //判断是否有token
        if (token == null || token.isEmpty()) {
            log.info("令牌为空，响应401");
            //返回响应码401
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }
        //解析token
        try {
            Claims claims = jwtUtils.parseToken(token);
            Integer empId = Integer.valueOf(claims.get("id").toString());
            ThreadLocalUtils.set(empId);
        } catch (Exception e) {
            log.info("令牌解析异常，响应401");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }
        //放行
        log.info("令牌解析成功，放行请求");
        return true;
        }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception
        {
        ThreadLocalUtils.remove();
        }
}
