package com.example.app.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.app.pojo.entity.SysUser;
import org.apache.ibatis.annotations.Mapper;

import java.util.Map;

@Mapper
public interface SysUserMapper extends BaseMapper<SysUser> {

    SysUser selectByNameAndPW(Map<String,String> params);
    SysUser selectByName(String username);
    Integer updataLoginTime(String username);
}
