package com.bytemyth.topic.application.controller;


import com.bytemyth.topic.application.convert.TopicCategoryDTOConverter;
import com.bytemyth.topic.application.dto.TopicCategoryDTO;
import com.bytemyth.topic.common.entity.Result;
import com.bytemyth.topic.domain.entity.TopicCategoryBo;
import com.bytemyth.topic.domain.service.TopicCategoryDomainService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @Author: OlderHard
 * @CreateTime: 2024-11-06
 * @Description: 题目分类
 * @Version: 1.0
 */
@RestController
@RequestMapping("topic/category")
public class TopicCategoryController {

    @Autowired
    private TopicCategoryDomainService topicCategoryDomainService;

    @PostMapping("/add")
    public Result add(@RequestBody TopicCategoryDTO topicCategoryDTO) {
        try {
            TopicCategoryBo topicCategoryBo = TopicCategoryDTOConverter.INSTANCE.convertBoToCategory(topicCategoryDTO);
            topicCategoryDomainService.add(topicCategoryBo);
            return Result.ok();
        } catch (Exception e) {
            return Result.fail();
        }
    }
}
