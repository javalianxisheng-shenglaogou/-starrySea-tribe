package com.bytemyth.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/*
 * 网关启动器
 *
 * @Param
 * @Return null
 * @Author LittleBear
 * @Date 2024/11/21 1:04
 **/
@SpringBootApplication
@ComponentScan("com.bytemyth")
public class GatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayApplication.class);
    }

}
