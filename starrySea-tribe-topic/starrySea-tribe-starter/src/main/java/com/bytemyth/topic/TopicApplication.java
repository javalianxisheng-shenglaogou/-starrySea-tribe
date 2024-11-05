package com.bytemyth.topic;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan("com.bytemyth")
//@MapperScan("com.bytemyth.**.mapper")
public class TopicApplication {
    public static void main(String[] args) {
        SpringApplication.run(TopicApplication.class);
    }
}
