package com.example.app.utils;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.stereotype.Component;

@Component
public class MyBCrypt {

    /**
     * 加密
     * @param ps 要加密的密码
     * @return
     */
    public String hash(String ps){
        ps = BCrypt.hashpw(ps, BCrypt.gensalt());
        return ps;
    }

    /**
     * 对比
     * @param ps    要校验的密码
     * @param dbps  数据库存储的密码
     * @return
     */
    public Boolean check(String ps,String dbps){
        boolean checkpw = BCrypt.checkpw(ps, dbps);
        return checkpw;
    }

}
