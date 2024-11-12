package com.bytemyth.topic.application.controller;

import com.alibaba.fastjson.JSON;
import com.bytemyth.topic.application.convert.TopicCategoryDTOConverter;
import com.bytemyth.topic.application.dto.TopicCategoryDTO;
import com.bytemyth.topic.common.entity.Result;
import com.bytemyth.topic.domain.convert.TopicCategoryConverter;
import com.bytemyth.topic.domain.enetity.TopicCategoryBO;
import com.bytemyth.topic.domain.service.TopicCategoryDomainService;
import com.google.common.base.Preconditions;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 题目分类controller
 *
 * @author : LittleBear
 * @description :分类的crud接口
 * @createDate : 2024/11/5 20:47
 */
@RestController
@RequestMapping("/topic/category")
@Slf4j
@Validated
public class TopicCategoryController {

    @Resource
    private TopicCategoryDomainService topicCategoryDomainService;
    /**
     * 新增分类
     *
     * @param topicCategoryDTO 分类信息
     * @return 新增结果
     */
    @PostMapping("/add")
    public Result<Boolean> add(@RequestBody TopicCategoryDTO topicCategoryDTO){
       try {
           if (log.isInfoEnabled()) {
               log.info("TopicCategoryController.add.dto:{}", JSON.toJSONString(topicCategoryDTO));
           }
           Preconditions.checkNotNull(topicCategoryDTO.getCategoryType(),"分类类型不能为空");
           Preconditions.checkArgument(!StringUtils.isBlank(topicCategoryDTO.getCategoryName()),"分类名称不能为空");
           Preconditions.checkNotNull(topicCategoryDTO.getParentId(),"分类父级id不能为空");

           TopicCategoryBO topicCategoryBO = TopicCategoryDTOConverter.INSTANCE.convertToCategoryBO(topicCategoryDTO);
           topicCategoryDomainService.add(topicCategoryBO);
           return Result.ok("新增成功");
       }catch (Exception e){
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
            if (log.isInfoEnabled()) {
                log.info("TopicCategoryController.queryTopicCategory.dto:{}", JSON.toJSONString(topicCategoryDTO));
            }
            TopicCategoryBO topicCategoryBO = TopicCategoryDTOConverter.INSTANCE.convertToCategoryBO(topicCategoryDTO);
            List<TopicCategoryBO> topicCategoryBOList = topicCategoryDomainService.queryList(topicCategoryBO);
            List<TopicCategoryDTO> topicCategoryDTOList = TopicCategoryDTOConverter.INSTANCE.convertToCategoryListDTO(topicCategoryBOList);
            return Result.ok(topicCategoryDTOList);
        }catch (Exception e){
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
            if (log.isInfoEnabled()) {
                log.info("TopicCategoryController.queryTopicCategory.dto:{}", JSON.toJSONString(topicCategoryDTO));
            }
            TopicCategoryBO topicCategoryBO = TopicCategoryDTOConverter.INSTANCE.convertToCategoryBO(topicCategoryDTO);
            List<TopicCategoryBO> topicCategoryBOList = topicCategoryDomainService.queryList(topicCategoryBO);
            List<TopicCategoryDTO> topicCategoryDTOList = TopicCategoryDTOConverter.INSTANCE.convertToCategoryListDTO(topicCategoryBOList);
            return Result.ok(topicCategoryDTOList);
        }catch (Exception e){
            log.error("TopicCategoryController.queryTopicCategory.error:{}", e.getMessage(), e);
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
            if (log.isInfoEnabled()) {
                log.info("TopicCategoryController.updateTopicCategory.dto:{}", JSON.toJSONString(topicCategoryDTO));
            }
            TopicCategoryBO topicCategoryBO = TopicCategoryDTOConverter.INSTANCE.convertToCategoryBO(topicCategoryDTO);
            boolean update = topicCategoryDomainService.update(topicCategoryBO);
            return Result.ok(update);
        }catch (Exception e){
            log.error("TopicCategoryController.updateTopicCategory.error:{}", e.getMessage(), e);
            return Result.fail("更新失败");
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
            if (log.isInfoEnabled()) {
                log.info("TopicCategoryController.updateTopicCategory.dto:{}", JSON.toJSONString(topicCategoryDTO));
            }
            TopicCategoryBO topicCategoryBO = TopicCategoryDTOConverter.INSTANCE.convertToCategoryBO(topicCategoryDTO);
            boolean delete = topicCategoryDomainService.delete(topicCategoryBO);
            return Result.ok(delete);
        }catch (Exception e){
            log.error("TopicCategoryController.deleteTopicCategory.error:{}", e.getMessage(), e);
            return Result.fail("删除失败");
        }
    }
}
