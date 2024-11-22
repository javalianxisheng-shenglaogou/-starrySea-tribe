package com.bytemyth.topic.application.controller;


import com.bytemyth.topic.application.convert.TopicCategoryDTOConverter;
import com.bytemyth.topic.application.dto.TopicCategoryDTO;
import com.bytemyth.topic.common.entity.Result;
import com.bytemyth.topic.domain.entity.TopicCategoryBo;
import com.bytemyth.topic.domain.service.TopicCategoryDomainService;
import org.apache.commons.lang3.StringUtils;
import com.google.common.base.Preconditions;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Author: OlderHard
 * @CreateTime: 2024-11-06
 * @Description: 题目分类
 * @Version: 1.0
 */
@RestController
@RequestMapping("topic/category")
@Slf4j
public class TopicCategoryController {

    @Autowired
    private TopicCategoryDomainService topicCategoryDomainService;

    /**
     * @Description: 新增分类
     * @param: topicCategoryDTO
     * @return: Result
     */

    @PostMapping("/add")
    public Result add(@RequestBody TopicCategoryDTO topicCategoryDTO) {
        try {
            Preconditions.checkNotNull(topicCategoryDTO.getCategoryType(),"分类类型不能为空");
            Preconditions.checkArgument(!StringUtils.isBlank(topicCategoryDTO.getCategoryName()),"分类名称不能为空");
            Preconditions.checkNotNull(topicCategoryDTO.getParentId(),"分类父级id不能为空");

            TopicCategoryBo topicCategoryBo = TopicCategoryDTOConverter.INSTANCE.convertBoToCategory(topicCategoryDTO);
            TopicCategoryBo topicCategoryBo1=topicCategoryDomainService.queryByCategoryName(topicCategoryBo);
            if (topicCategoryBo1 != null) {
                return Result.fail("已存在，不可重复增加");
            }
            topicCategoryDomainService.add(topicCategoryBo);
            return Result.ok();
        } catch (Exception e) {
            log.error("TopicCategoryController.add.error:{}",e.getMessage(),e);
            return Result.fail("新增分类失败");
        }
    }

    /**
     * @Description: 查询一级分类
     * @param: topicCategoryDTO
     * @return: Result
     */

    @PostMapping("/queryTopicCategory")
    public Result query(@RequestBody TopicCategoryDTO topicCategoryDTO){
        try {
            TopicCategoryBo topicCategoryBo = TopicCategoryDTOConverter.INSTANCE.convertBoToCategory(topicCategoryDTO);
            List<TopicCategoryBo> topicCategoryBoList=topicCategoryDomainService.query(topicCategoryBo);
            return Result.ok(TopicCategoryDTOConverter.INSTANCE.convertCategoryListToCategoryDTOList(topicCategoryBoList));
        } catch (Exception e) {
            log.error("TopicCategoryController.queryTopicCategory.error:{}", e.getMessage(), e);
            return Result.fail("查询失败");
        }
    }

    /**
     * @Description: 查询二级分类
     * @param: topicCategoryDTO
     * @return: Result
     */

    @PostMapping("/querySecondTopicCategory")
    public Result querySecond(@RequestBody TopicCategoryDTO topicCategoryDTO){
        try {
            TopicCategoryBo topicCategoryBo = TopicCategoryDTOConverter.INSTANCE.convertBoToCategory(topicCategoryDTO);
            List<TopicCategoryBo> topicCategoryBoList=topicCategoryDomainService.query(topicCategoryBo);
            return Result.ok(TopicCategoryDTOConverter.INSTANCE.convertCategoryListToCategoryDTOList(topicCategoryBoList));
        } catch (Exception e) {
            log.error("TopicCategoryController.queryTopicCategory.error:{}", e.getMessage(), e);
            return Result.fail("查询失败");
        }
    }

    /**
     * @Description: 查询分类及标签一次性
     * @param: TopicCategoryDTO
     * @return: Result<List<TopicCategoryDTO>>
     */

    @PostMapping("queryCategoryAndLabel")
    public Result<List<TopicCategoryDTO>> queryCategoryAndLabel(@RequestBody TopicCategoryDTO topicCategoryDTO){
        try {
            Preconditions.checkNotNull(topicCategoryDTO.getId(),"分类id不能为空");
            TopicCategoryBo topicCategoryBo = TopicCategoryDTOConverter.INSTANCE.convertBoToCategory(topicCategoryDTO);
            List<TopicCategoryBo> topicCategoryBoList=topicCategoryDomainService.queryCategoryAndLabel(topicCategoryBo);
            return Result.ok(TopicCategoryDTOConverter.INSTANCE.convertCategoryListToCategoryDTOList(topicCategoryBoList));
        } catch (Exception e) {
            log.error("TopicCategoryController.queryCategoryAndLabel.error:{}", e.getMessage(), e);
            return Result.fail("查询失败");
        }
    }

    /**
     * @Description: 更新分类
     * @param: topicCategoryDTO
     * @return: Result
     */

    @PostMapping("/updateTopicCategory")
    public Result update(@RequestBody TopicCategoryDTO topicCategoryDTO){
        try {
            TopicCategoryBo topicCategoryBo = TopicCategoryDTOConverter.INSTANCE.convertBoToCategory(topicCategoryDTO);
            topicCategoryDomainService.update(topicCategoryBo);
            return Result.ok();
        } catch (Exception e) {
            log.error("TopicCategoryController.queryTopicCategory.error:{}", e.getMessage(), e);
            return Result.fail("查询失败");
        }
    }

    /**
     * @Description: 删除分类
     * @param: topicCategoryDTO
     * @return: Result
     */

    @PostMapping("deleteTopicCategory")
    public Result delete(@RequestBody TopicCategoryDTO topicCategoryDTO){
        try {
            topicCategoryDomainService.deleteById(topicCategoryDTO.getId());
            return Result.ok();
        } catch (Exception e) {
            log.error("TopicCategoryController.deleteTopicCategory.error:{}", e.getMessage(), e);
            return Result.fail("删除失败");
        }
    }
}
