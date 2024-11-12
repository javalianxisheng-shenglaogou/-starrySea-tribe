package com.bytemyth.topic.application.controller;

import com.alibaba.fastjson.JSON;
import com.bytemyth.topic.application.convert.TopicCategoryDTOConverter;
import com.bytemyth.topic.application.convert.TopicLabelDTOConverter;
import com.bytemyth.topic.application.dto.TopicLabelDTO;
import com.bytemyth.topic.common.entity.Result;
import com.bytemyth.topic.domain.enetity.TopicLabelBO;
import com.bytemyth.topic.domain.service.TopicLabelDomainService;
import com.google.common.base.Preconditions;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author : LittleBear
 * @description :
 * @createDate : 2024/11/7 16:47
 */
@RestController
@RequestMapping("/topic/label")
@Slf4j
public class TopicLabelController {

    @Resource
    private TopicLabelDomainService topicLabelDomainService;

    @PostMapping("/add")
    public Result<Boolean> add(@RequestBody TopicLabelDTO topicLabelDTO){
        try {
            if (log.isInfoEnabled()) {
                log.info("TopicLabelController.add.dto:{}", JSON.toJSONString(topicLabelDTO));
            }
            Preconditions.checkArgument(!StringUtils.isBlank(topicLabelDTO.getLabelName()),"标签名称不能为空");
            Preconditions.checkNotNull(topicLabelDTO.getSortNum(),"标签排序不能为空");
            Preconditions.checkNotNull(topicLabelDTO.getCategoryId(),"标签分类类型不能为空");
            TopicLabelBO topicLabelBO = TopicLabelDTOConverter.INSTANCE.convertToLabelBO(topicLabelDTO);
            topicLabelDomainService.add(topicLabelBO);
            return Result.ok("新增成功");
        }catch(Exception e){
            log.error("TopicLabelController.add.error:{}",e.getMessage(),e);
            return Result.fail("新增分类失败");
        }
    }

    @PostMapping("/update")
    public Result<Boolean> update(@RequestBody TopicLabelDTO topicLabelDTO) {
        try {
            if (log.isInfoEnabled()) {
                log.info("TopicLabelController.update.dto:{}", JSON.toJSONString(topicLabelDTO));
            }
            Preconditions.checkArgument(!StringUtils.isBlank(topicLabelDTO.getLabelName()), "标签名称不能为空");
            TopicLabelBO topicLabelBO = TopicLabelDTOConverter.INSTANCE.convertToLabelBO(topicLabelDTO);
            topicLabelDomainService.update(topicLabelBO);
            return Result.ok("更新成功");
        } catch (Exception e) {
            log.error("TopicLabelController.update.error:{}", e.getMessage(), e);
            return Result.fail("更新失败");
     }
    }

    @PostMapping("/delete")
    public Result<Boolean> delete(@RequestBody TopicLabelDTO topicLabelDTO) {
        try {
            if (log.isInfoEnabled()) {
                log.info("TopicLabelController.delete.dto:{}", JSON.toJSONString(topicLabelDTO));
            }
            TopicLabelBO topicLabelBO = TopicLabelDTOConverter.INSTANCE.convertToLabelBO(topicLabelDTO);
            topicLabelDomainService.delete(topicLabelBO);
            return Result.ok("删除成功");
        } catch (Exception e) {
            log.error("TopicLabelController.update.error:{}", e.getMessage(), e);
            return Result.fail("删除失败");
        }
    }

    @PostMapping("/queryTopicCategory")
    public Result<List<TopicLabelDTO>> queryTopicCategory(@RequestBody TopicLabelDTO topicLabelDTO) {
        try {
            if (log.isInfoEnabled()) {
                log.info("TopicLabelController.queryTopicCategory.dto:{}", JSON.toJSONString(topicLabelDTO));
            }
            TopicLabelBO topicLabelBO = TopicLabelDTOConverter.INSTANCE.convertToLabelBO(topicLabelDTO);
            List<TopicLabelBO> topicLabelBOList = topicLabelDomainService.queryList(topicLabelBO);
            List<TopicLabelDTO> topicLabelDTOList = TopicLabelDTOConverter.INSTANCE.convertToLabelListDTO(topicLabelBOList);
            return Result.ok(topicLabelDTOList);
        } catch (Exception e) {
            log.error("TopicLabelController.queryTopicCategory.error:{}", e.getMessage(), e);
            return Result.fail("查询失败");
        }
    }
}
