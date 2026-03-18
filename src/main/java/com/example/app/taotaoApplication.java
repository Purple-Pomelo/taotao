package com.example.app;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@MapperScan("com.example.app.mapper")
@SpringBootApplication
public class taotaoApplication {

    public static void main(String[] args) {
        SpringApplication.run(taotaoApplication.class, args);
    }

}
