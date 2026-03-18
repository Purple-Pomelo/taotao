package com.example.app.controller.userController;

import com.example.app.common.enums.ResultCode;
import com.example.app.common.dto.Result;
import com.example.app.pojo.entity.SysUser;
import com.example.app.pojo.vo.LoginForm;
import com.example.app.pojo.vo.RegisterFrom;
import com.example.app.service.SysUserService;
import com.example.app.utils.MyBCrypt;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/user")
@RestController
public class UserController {

    private final SysUserService sysUserService;

    public UserController(SysUserService sysUserService) {
        this.sysUserService = sysUserService;
    }


    /**
     * 登录
     * @param loginForm 表单信息
     * @param response
     * @return
     *
     * @RequestBody 接收 JSON 格式的表单数据
     */
    @PostMapping("/login")
    public Result login(@RequestBody LoginForm loginForm, HttpServletResponse response) {
        System.out.println("------login------");
        System.out.println("JSON 接收loginForm表单：" + loginForm);
        sysUserService.selectByNameAndPW(loginForm);
        return Result.success();
    }

    /**
     * 注册
     * @param registerFrom
     * @param response
     * @return
     */
    @PostMapping("/register")
    public Result register(@RequestBody RegisterFrom registerFrom,HttpServletResponse response){
        System.out.println("------register------");
        System.out.println("JSON 接收loginForm表单：" + registerFrom);
        sysUserService.addUser(registerFrom);
        return Result.success();
    }


















}
