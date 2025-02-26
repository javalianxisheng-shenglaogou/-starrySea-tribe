package com.bytemyth.topic.application.controller;


import com.bytemyth.topic.application.convert.TopicCategoryDTOConverter;
import com.bytemyth.topic.application.convert.TopicLabelDTOConverter;
import com.bytemyth.topic.application.dto.TopicCategoryDTO;
import com.bytemyth.topic.application.dto.TopicLabelDTO;
import com.bytemyth.topic.common.entity.Result;
import com.bytemyth.topic.domain.entity.TopicCategoryBo;
import com.bytemyth.topic.domain.service.TopicCategoryDomainService;
import com.bytemyth.topic.infra.basic.entity.TopicCategory;
import org.apache.commons.lang3.StringUtils;
import com.google.common.base.Preconditions;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author: OlderHard
 * @CreateTime: 2024-11-06
 * @Description: 题目分类
 * @Version: 1.0
 */
@RestController
@RequestMapping("/subject/category")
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

    /*
     * 查询分类列表
     *
     * @Param [com.bytemyth.topic.application.dto.TopicCategoryDTO]
     * @Return Result<List<TopicCategoryDTO>>
     * @Author LittleBear
     * @Date 2024/11/6 0:59
     **/
    @PostMapping("/queryTopicCategory")
    public Result<List<TopicCategoryDTO>> queryTopicCategory(@RequestBody TopicCategoryDTO topicCategoryDTO){
        try {
            TopicCategoryBo topicCategoryBo = TopicCategoryDTOConverter.INSTANCE.convertBoToCategory(topicCategoryDTO);
            List<TopicCategoryBo> topicCategoryBoList=topicCategoryDomainService.query(topicCategoryBo);
            return Result.ok(TopicCategoryDTOConverter.INSTANCE.convertCategoryListToCategoryDTOList(topicCategoryBoList));
        } catch (Exception e) {
            log.error("TopicCategoryController.queryTopicCategory.error:{}", e.getMessage(), e);
            return Result.fail("查询失败");
        }
    }

    /*
     * 查询二级分类列表
     *
     * @Param [com.bytemyth.topic.application.dto.TopicCategoryDTO]
     * @Return Result<List<TopicCategoryDTO>>
     * @Author LittleBear
     * @Date 2024/11/7 11:45
     **/
    @PostMapping("/querySecondTopicCategory")
    public Result<List<TopicCategoryDTO>> querySecondTopicCategory(@RequestBody TopicCategoryDTO topicCategoryDTO){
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
            List<TopicCategoryDTO> dtoList = new ArrayList<>();
            topicCategoryBoList.forEach(bo ->{
                TopicCategoryDTO dto = TopicCategoryDTOConverter.INSTANCE.convertCategoryToBo(bo);
                List<TopicLabelDTO> labelDTOS = TopicLabelDTOConverter.INSTANCE.convertTopicLabelListToTopicLabelDTOList(bo.getLabelBoList());
                dto.setLabelDTOList(labelDTOS);
                dtoList.add(dto);
            });
            return Result.ok(dtoList);
        } catch (Exception e) {
            log.error("TopicCategoryController.queryCategoryAndLabel.error:{}", e.getMessage(), e);
            return Result.fail("查询失败");
        }
    }

    /*
     * 更新分类信息
     *
     * @Param [com.bytemyth.topic.application.dto.TopicCategoryDTO]
     * @Return Result<Boolean>
     * @Author LittleBear
     * @Date 2024/11/7 16:44
     **/
    @PostMapping("/updateTopicCategory")
    public Result<Boolean> updateTopicCategory(@RequestBody TopicCategoryDTO topicCategoryDTO){
        try {
            TopicCategoryBo topicCategoryBo = TopicCategoryDTOConverter.INSTANCE.convertBoToCategory(topicCategoryDTO);
            topicCategoryDomainService.update(topicCategoryBo);
            return Result.ok();
        } catch (Exception e) {
            log.error("TopicCategoryController.queryTopicCategory.error:{}", e.getMessage(), e);
            return Result.fail("查询失败");
        }
    }

    /*
     *删除分类信息
     *
     * @Param [com.bytemyth.topic.application.dto.TopicCategoryDTO]
     * @Return Result<Boolean>
     * @Author LittleBear
     * @Date 2024/11/7 16:44
     **/
    @PostMapping("/deleteTopicCategory")
    public Result<Boolean> deleteTopicCategory(@RequestBody TopicCategoryDTO topicCategoryDTO){
        try {
            topicCategoryDomainService.deleteById(topicCategoryDTO.getId());
            return Result.ok();
        } catch (Exception e) {
            log.error("TopicCategoryController.deleteTopicCategory.error:{}", e.getMessage(), e);
            return Result.fail("删除失败");
        }
    }
}
