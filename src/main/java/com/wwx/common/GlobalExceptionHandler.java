package com.wwx.common;

import com.wwx.exception.LoginException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler
    public Result handleException(Exception e){
        log.error("出现错误");
        return Result.error(e.getMessage());
    }

    @ExceptionHandler
    public Result handleLoginException(LoginException e){
        log.error("登陆时出现错误");
        return Result.error(e.getMessage());
    }
}
