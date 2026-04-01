package com.example.app.exception;


import com.example.app.common.enums.ResultCode;

public class BusinessException extends RuntimeException{
    private int code;
    private String msg;

    public BusinessException(String msg){
        this.code = 500;
        this.msg = msg;
    }
    public BusinessException(int code, String msg){
        this.code = code;
        this.msg = msg;
    }
    public BusinessException(ResultCode Rcode, String msg){
        this.code = Rcode.getCode();
        this.msg = msg;
    }

    public int getCode(){
        return code;
    }
    public String getMsg(){
        return msg;
    }
}
