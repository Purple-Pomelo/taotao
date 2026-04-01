package com.example.app.pojo.vo;

import lombok.Data;

@Data
public class RegisterFrom {

    private String username;
    private String password;
    private String confirmPwd;
    private String phone;
    private String email;

}
