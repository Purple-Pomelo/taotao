package com.example.app.config.autoFill;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.example.app.annotation.autoFill.UseUserHandler;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class UserMetaObjectHandler implements MetaObjectHandler {
    @Override
    public void insertFill(MetaObject metaObject) {
        Class<?> clazz = metaObject.getOriginalObject().getClass();
        if (clazz.isAnnotationPresent(UseUserHandler.class)){
            this.strictInsertFill(metaObject,"createTime", LocalDateTime.class,LocalDateTime.now());
            this.strictInsertFill(metaObject,"updateTime", LocalDateTime.class,LocalDateTime.now());
            return;
        }
        return;


    }

    @Override
    public void updateFill(MetaObject metaObject) {
        Class<?> clazz = metaObject.getOriginalObject().getClass();
        if (!clazz.isAnnotationPresent(UseUserHandler.class)){
            this.strictInsertFill(metaObject,"updateTime", LocalDateTime.class,LocalDateTime.now());
            return;
        }
        return;
    }
}
