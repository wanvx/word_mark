package com.wwx.common;

import com.wwx.exception.LoginException;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;
@Slf4j
@Component
public class Interceptor implements HandlerInterceptor {
    @Autowired
    private JwtUtils jwtUtils;
    //拦截请求
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //获取请求路径，判断是否是登录请求
        String requestULI = request.getRequestURI();
        if(requestULI.contains("/login")){
            log.info("登陆请求，放行");
            return true;
        }
        //判断令牌是否为空或者是否有效
        String token = request.getHeader("token");
        if(token == null || token.isEmpty()){
            log.info("令牌为空");
            throw new LoginException("令牌为空");
        }
        //方便后续测试
//        if(token.equals("pass")){
//            log.info("使用了测试令牌");
//            return true;
//        }
        Claims claims;
        try {
            claims = jwtUtils.parseToken(token);
        } catch (Exception e) {
            log.info("令牌不合法");
            throw new LoginException("令牌不合法");
        }

        Integer userId = claims.get("userId", Integer.class);
        if(userId == null){
            throw new LoginException("令牌缺少用户信息");
        }
        request.setAttribute("userId",userId);
        //无问题放行
        return true;
    }


    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable ModelAndView modelAndView) throws Exception {
        HandlerInterceptor.super.postHandle(request, response, handler, modelAndView);
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable Exception ex) throws Exception {
        HandlerInterceptor.super.afterCompletion(request, response, handler, ex);
    }
}
