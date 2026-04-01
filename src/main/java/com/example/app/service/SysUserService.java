package com.example.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.app.common.dto.Result;
import com.example.app.pojo.entity.SysUser;
import com.example.app.pojo.vo.LoginForm;
import com.example.app.pojo.vo.RegisterFrom;

public interface SysUserService extends IService<SysUser> {

    Result<SysUser> selectByNameAndPW(LoginForm loginForm);
//    Result<SysUser> selectByUserNameResult(String username, String password);
    Result addUser(RegisterFrom registerFrom);
    Integer updateLoadTime(String username);

}
