package com.example.app.common.dto;

import com.example.app.common.enums.ResultCode;
import lombok.Data;

@Data
public class Result<T> {
    private int code;
    private String msg;
    private T data;

    public Result() {
    }

    public Result(ResultCode resultCode, T data) {
        this.code = resultCode.getCode();
        this.msg = resultCode.getMsg();
        this.data = data;
    }


    //成功返回
    public static <T> Result<T> success(){
        return new Result<>(ResultCode.SUCCESS,null);
    }

    public static <T> Result success(T data){
        return new Result<>(ResultCode.SUCCESS,data);
    }

    //失败返回
    public static <T> Result<T> error(ResultCode resultCode){
        return new Result<>(resultCode,null);
    }

    public static <T> Result<T> error(ResultCode resultCode,T data){
        return new Result<>(resultCode,data);
    }

    public static <T> Result<T> error(int code,String msg){
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMsg(msg);
        result.setData(null);
        return result;
    }

}
