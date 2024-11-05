package com.bytemyth.topic.application.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author: OlderHard
 * @CreateTime: 2024-11-05
 * @Description: 测试
 * @Version: 1.0
 */

@RestController
@RequestMapping
public class testController {
    /**
     * @Description: 测试接口
     * @param: null
     * @return: String
     * @Author:  OlderHard
     * @date:  2024/11/5 20:04
     */

    @GetMapping("/test")
    public String test() {
        return "I am a meiMo";
    }
}
