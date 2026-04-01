package com.example.app.common.enums;

public enum ResultCode {
    SUCCESS(200, "操作成功"),
    PARAM_ERROR(400, "参数错误"),
    UNAUTHORIZED(401, "未登录或token过期"),
    FORBIDDEN(403, "无权限访问"),
    NOT_FOUND(404, "资源不存在"),
    SYSTEM_ERROR(500, "服务器内部错误"),
    ALREADY_EXISTS(601,"数据重复/已存在");

    private final int code;
    private final String msg;

    ResultCode(int code, String msg) {
        this.code =code;
        this.msg = msg;
    }

    public int getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }
}
