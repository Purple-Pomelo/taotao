package com.example.app.exception.handler;

import com.example.app.common.dto.Result;
import com.example.app.common.enums.ResultCode;
import com.example.app.exception.BusinessException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public Result handlerException(Exception e){
        e.printStackTrace();
        return Result.error(ResultCode.SYSTEM_ERROR,"服务异常");
    }

    @ExceptionHandler(RuntimeException.class)
    public Result handlerRuntime(RuntimeException e){
        e.printStackTrace();
        return Result.error(ResultCode.SYSTEM_ERROR,"服务异常");
    }

    @ExceptionHandler(BusinessException.class)
    public Result handlerBusiness(BusinessException e){
        e.printStackTrace();
        return Result.error(e.getCode(),e.getMsg());
    }
}
