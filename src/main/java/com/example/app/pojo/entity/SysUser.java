package com.example.app.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.example.app.annotation.autoFill.UseUserHandler;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 系统用户实体类（对应数据库 sys_user 表）
 * 注解说明：
 * - @Data：Lombok 注解，自动生成 getter/setter/toString 等方法，简化代码
 * - @TableName：指定对应的数据表名
 */
@Data
@TableName("sys_user")
@UseUserHandler
public class SysUser {

    /**
     * 用户主键（对应数据库 id 字段）
     * - @TableId：标注主键字段
     * - type = IdType.AUTO：主键自增（对应数据库 AUTO_INCREMENT）
     * 使用Long类型接收bigint类型（8字节64位）
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 登录用户名（对应数据库 username 字段）
     */
    private String username;

    /**
     * 加密后的密码（对应数据库 password 字段）
     */
    private String password;

    /**
     * 手机号（对应数据库 phone 字段）
     */
    private String phone;

    /**
     * 邮箱（对应数据库 email 字段）
     */
    private String email;

    /**
     * 用户昵称（对应数据库 nickname 字段）
     */
    private String nickname;

    /**
     * 头像URL（对应数据库 avatar 字段）
     */
    private String avatar;

    /**
     * 性别：0-未知 1-男 2-女（对应数据库 gender 字段）
     * 建议用枚举类优化，这里简化为 Integer
     */
    private Integer gender;

    /**
     * 用户类型：0-普通用户 1-后台管理员 2-超级管理员（对应数据库 user_type 字段）
     */
    private Integer userType;

    /**
     * 账号状态：0-禁用 1-正常 2-锁定（对应数据库 status 字段）
     */
    private Integer status;

    /**
     * 逻辑删除标记：0-未删除 1-已删除（对应数据库 deleted 字段）
     * - @TableLogic：MyBatis-Plus 逻辑删除注解，自动处理删除逻辑
     */
    @TableLogic(value = "0", delval = "1")
    private Integer deleted;

    /**
     * 创建时间（对应数据库 create_time 字段）
     * - @TableField(fill = FieldFill.INSERT)：插入时自动填充（需配置填充处理器）
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间（对应数据库 update_time 字段）
     * - @TableField(fill = FieldFill.INSERT_UPDATE)：插入/更新时自动填充
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 最后登录时间（对应数据库 last_login_time 字段）
     */
    private LocalDateTime lastLoginTime;

    // 扩展：如果需要忽略数据库中不存在的字段，添加 @TableField(exist = false)
    // @TableField(exist = false)
    // private String tempField; // 仅代码中使用，不映射到数据库
}