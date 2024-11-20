package com.bytemyth.wx;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/*
 * 微信服务启动器
 *
 * @Param
 * @Return null
 * @Author LittleBear
 * @Date 2024/11/19 11:04
 **/
@SpringBootApplication
@ComponentScan("com.bytemyth")
public class WxApplication {

    public static void main(String[] args) {
        SpringApplication.run(WxApplication.class);
    }

}
