package com.bytemyth.auth;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * @author : LittleBear
 * @description :
 * @createDate : 2024/11/18 10:08
 */
@SpringBootApplication
@ComponentScan("com.bytemyth")
@MapperScan("com.bytemyth.**.mapper")
public class AuthApplication {
    public static void main(String[] args) {
        SpringApplication.run(AuthApplication.class);
    }

}
