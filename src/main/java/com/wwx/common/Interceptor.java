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

    //拦截请求，在所有程序运行前执行
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //request是请求携带的数据，response是响应给前端的数据，handler装着本次请求所需的方法，可以在后期改进时用于判断是否放行
        //记录当前时间，用于计算该请求到完成响应的时间，主要用于优化代码时的检查
        request.setAttribute("startTime", System.currentTimeMillis());

        //获取请求路径，判断是否是登录请求
//        String requestULI = request.getRequestURI();
//        if(requestULI.contains("/login") || requestULI.contains("/register")){
//            log.info("登陆/注册 请求，放行");
//            return true;
//        }
        //判断令牌是否为空或者是否有效
        String token = request.getHeader("token");
        if(token == null || token.isEmpty()){
            log.info("令牌为空");
            throw new LoginException("令牌为空");
        }
        Claims claims;
        try {
            claims = jwtUtils.parseToken(token);
            //log.info(claims.toString());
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

    //在所有程序结束后运行
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable Exception ex) throws Exception {
        //HandlerInterceptor.super.afterCompletion(request, response, handler, ex);
        Long start = (Long) request.getAttribute("startTime");
        if (start != null) {
            log.info("{} {} 耗时 {} ms", request.getMethod(),
                    request.getRequestURI(), System.currentTimeMillis() - start);
        }
    }
}
