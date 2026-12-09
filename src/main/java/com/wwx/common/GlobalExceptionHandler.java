package com.wwx.common;

import com.wwx.exception.DataValidationException;
import com.wwx.exception.LoginException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler
    public Result handleException(Exception e){
        log.error("出现错误");
        log.error(e.toString());
        return Result.error(e.getMessage());
    }

    @ExceptionHandler
    public Result handleLoginException(LoginException e){
        log.error("登陆时出现错误");
        return Result.error(e.getMessage());
    }

    @ExceptionHandler
    public Result handleHttpMessageNotReadableException(HttpMessageNotReadableException e){
        log.info("输入了不合法的数据");
        return Result.error("输入的数据不合法，请重试");
    }

    @ExceptionHandler
    public Result handleDataValidationException(DataValidationException e){
        log.info("用户输入的数据不正确");
        return Result.error(e.getMessage());
    }
}
