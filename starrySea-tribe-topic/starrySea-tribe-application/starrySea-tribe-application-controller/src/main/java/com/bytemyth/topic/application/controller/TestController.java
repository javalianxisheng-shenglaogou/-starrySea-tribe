package com.bytemyth.topic.application.controller;


import com.alibaba.fastjson.JSON;
import com.bytemyth.topic.common.entity.PageResult;
import com.bytemyth.topic.infra.basic.entity.TopicCategory;
import com.bytemyth.topic.infra.basic.entity.TopicInfoEs;
import com.bytemyth.topic.infra.basic.service.TopicCategoryService;
import com.bytemyth.topic.infra.basic.service.TopicEsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author: OlderHard
 * @CreateTime: 2024-11-05
 * @Description: 测试
 * @Version: 1.0
 */

@RestController
@RequestMapping("")
@Slf4j
public class TestController {

    @GetMapping("/test")
    public String test() {
        return "I am a meiMo";
    }

    @Autowired
    private TopicCategoryService topicCategoryService;

    @GetMapping("/test1")
    public String testOne(String name) {
        TopicCategory topicCategory = topicCategoryService.queryById(3L);
        return topicCategory.getCategoryName();
    }

    @Autowired
    private TopicEsService topicEsService;

    @PostMapping("/testQueryByKeyWorld")
    public void testQueryByKeyWorld() {
        TopicInfoEs topicInfoEs = new TopicInfoEs();
        topicInfoEs.setKeyWord("mysql");
        PageResult<TopicInfoEs> pageResult = topicEsService.queryTopicList(topicInfoEs);
        System.out.println(pageResult);
        log.info("testQueryByKeyWorld:{}", JSON.toJSONString(pageResult));
    }
}
