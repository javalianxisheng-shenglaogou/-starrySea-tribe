package com.bytemyth.topic.application.controller;


import com.bytemyth.topic.application.convert.TopicCategoryDTOConverter;
import com.bytemyth.topic.application.dto.TopicCategoryDTO;
import com.bytemyth.topic.common.entity.Result;
import com.bytemyth.topic.domain.entity.TopicCategoryBo;
import com.bytemyth.topic.domain.service.TopicCategoryDomainService;
import com.bytemyth.topic.infra.basic.service.impl.TopicCategoryServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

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
            TopicCategoryBo topicCategoryBo1=topicCategoryDomainService.queryByCategoryName(topicCategoryBo);
            if (topicCategoryBo1 != null) {
                return Result.fail("已存在，不可重复增加");
            }
            topicCategoryDomainService.add(topicCategoryBo);
            return Result.ok();
        } catch (Exception e) {
            return Result.fail();
        }
    }

    @PostMapping("/queryTopicCategory")
    public Result query(@RequestBody TopicCategoryDTO topicCategoryDTO){
        try {
            TopicCategoryBo topicCategoryBo = TopicCategoryDTOConverter.INSTANCE.convertBoToCategory(topicCategoryDTO);
            List<TopicCategoryBo> topicCategoryBoList=topicCategoryDomainService.query(topicCategoryBo);
            return Result.ok(TopicCategoryDTOConverter.INSTANCE.convertCategoryListToCategoryDTOList(topicCategoryBoList));
        } catch (Exception e) {
            return Result.fail();
        }
    }

    @PostMapping("/updateTopicCategory")
    public Result update(@RequestBody TopicCategoryDTO topicCategoryDTO){
        try {
            TopicCategoryBo topicCategoryBo = TopicCategoryDTOConverter.INSTANCE.convertBoToCategory(topicCategoryDTO);
            topicCategoryDomainService.update(topicCategoryBo);
            return Result.ok();
        } catch (Exception e) {
            return Result.fail();
        }
    }

    @PostMapping("deleteTopicCategory")
    public Result delete(@RequestBody TopicCategoryDTO topicCategoryDTO){
        try {
            topicCategoryDomainService.deleteById(topicCategoryDTO.getId());
            return Result.ok();
        } catch (Exception e) {
            return Result.fail();
        }
    }
}
