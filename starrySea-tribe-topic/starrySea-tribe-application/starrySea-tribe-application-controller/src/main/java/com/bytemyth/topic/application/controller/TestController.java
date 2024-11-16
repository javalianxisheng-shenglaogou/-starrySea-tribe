package com.bytemyth.topic.application.controller;


import com.bytemyth.topic.infra.basic.entity.TopicCategory;
import com.bytemyth.topic.infra.basic.service.TopicCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author: OlderHard
 * @CreateTime: 2024-11-05
 * @Description: 测试
 * @Version: 1.0
 */

@RestController
public class TestController {

    @GetMapping("/test")
    /**
     * @Description: 测试
     * @return: java.lang.String
     */

    public String test() {
        return "I am a meiMo";
    }

    @Autowired
    private TopicCategoryService topicCategoryService;

    @GetMapping("/test1")
    public String testOne(String name){
        TopicCategory topicCategory = topicCategoryService.queryById(3L);
        return topicCategory.getCategoryName();
    }
}
