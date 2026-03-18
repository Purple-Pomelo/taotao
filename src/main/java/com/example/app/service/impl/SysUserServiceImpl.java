package com.example.app.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.app.common.enums.ResultCode;
import com.example.app.common.dto.Result;
import com.example.app.exception.BusinessException;
import com.example.app.pojo.entity.SysUser;
import com.example.app.mapper.SysUserMapper;
import com.example.app.pojo.vo.LoginForm;
import com.example.app.pojo.vo.RegisterFrom;
import com.example.app.service.SysUserService;
import com.example.app.utils.MyBCrypt;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.HashMap;


@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper,SysUser> implements SysUserService {

    private final SysUserMapper sysUserMapper;
    private final MyBCrypt bCrypt;

    public SysUserServiceImpl(SysUserMapper sysUserMapper, MyBCrypt bCrypt) {
        this.sysUserMapper = sysUserMapper;
        this.bCrypt = bCrypt;
    }

    /**
     * 查询单个用户
     * @param loginForm
     * @return SysUser
     */
    @Override
    public Result<SysUser> selectByNameAndPW(LoginForm loginForm) {
        System.out.println("------selectByNameAndPW------");
//        HashMap<String, String> params = new HashMap<>();
//        params.put("username", loginForm.getUsername());
//        //错了，应该把数据拿出来对比
//        params.put("password",
//                bCrypt.hash(loginForm.getPassword()));

        SysUser user = sysUserMapper.selectByName(loginForm.getUsername());
        System.out.println(user);
        if (user == null){
            throw new BusinessException(ResultCode.NOT_FOUND,"用户不存在");
        }else if (!(bCrypt.check(loginForm.getPassword(), user.getPassword()))){
            System.out.println("密码错误");
            throw new BusinessException(ResultCode.PARAM_ERROR,"密码错误");
        }
        return Result.success(user);
    }


    /**
     * 添加用户
     * @param registerFrom
     * @return
     */
    @Override
    public Result addUser(RegisterFrom registerFrom) {
        System.out.println("------addUser------");
        SysUser user = new SysUser();
        BeanUtils.copyProperties(registerFrom,user);
        System.out.println(user);

        System.out.println(user.getUsername());
        //查看数据库，是否用户已存在
        if (sysUserMapper.selectByName(user.getUsername()) != null){
            throw new BusinessException(ResultCode.ALREADY_EXISTS,"用户已存在");
        }
        //加密
        String password = bCrypt.hash(user.getPassword());
        user.setPassword(password);
        //注册
        sysUserMapper.insert(user);
        return Result.success("注册成功");
    }
}
