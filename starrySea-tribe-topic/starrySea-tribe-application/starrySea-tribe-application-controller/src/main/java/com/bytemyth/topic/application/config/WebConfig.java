package com.bytemyth.topic.application.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
/**
 * @Author: LittleBear
 * @CreateTime: 2024-11-05
 * @Description: 测试接口
 * @Version: 1.0
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    /**
     * @Description: 测试接口，用于测试跨域配置
     * @param: null
     * @return: String 返回一个简单的测试消息
     * @Author: LittleBear
     * @date: 2024/11/5 20:04
     */

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowCredentials(false)
                .allowedOrigins("*")
                .allowedMethods("*");
    }
}
