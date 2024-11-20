package com.bytemyth.oss;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/*
 * oss服务启动器
 *
 * @Param
 * @Return null
 * @Author LittleBear
 * @Date 2024/11/20 18:25
 **/
@SpringBootApplication
@ComponentScan("com.bytemyth")
public class OssApplication {

    public static void main(String[] args) {
        SpringApplication.run(OssApplication.class);
    }

}
