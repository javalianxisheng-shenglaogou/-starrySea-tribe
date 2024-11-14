package com.bytemyth.topic.application.controller;


import com.bytemyth.topic.application.convert.TopicLabelDTOConverter;
import com.bytemyth.topic.application.dto.TopicCategoryDTO;
import com.bytemyth.topic.application.dto.TopicLabelDTO;
import com.bytemyth.topic.common.entity.Result;
import com.bytemyth.topic.domain.convert.TopicLabelConverter;
import com.bytemyth.topic.domain.entity.TopicLabelBo;
import com.bytemyth.topic.domain.service.TopicLabelDomainService;
import com.google.common.base.Preconditions;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.apache.commons.lang3.StringUtils;

import java.util.List;

/**
 * @Author: OlderHard
 * @CreateTime: 2024-11-12
 * @Description: 标签业务
 * @Version: 1.0
 */

@RestController
@RequestMapping("topic/label")
@Slf4j
public class TopicLabelController {

    @Autowired
    private TopicLabelDomainService topicLabelDomainService;

    /**
     * @Description: 新增标签
     * @param: topicLabelDTO
     * @return: Result
     */

    @PostMapping("/add")
    public Result add(@RequestBody TopicLabelDTO topicLabelDTO) {
        try {
            Preconditions.checkNotNull(topicLabelDTO.getSortNum(), "标签排序不能为空");
            Preconditions.checkNotNull(topicLabelDTO.getCategoryId(), "分类id不能为空");
            Preconditions.checkArgument(!StringUtils.isBlank(topicLabelDTO.getLabelName()), "标签名称不能为空");

            TopicLabelBo topicLabelBo = TopicLabelDTOConverter.INSTANCE.convertTopicLabelDTOToTopicLabelBo(topicLabelDTO);

            TopicLabelBo topicLabelBo1 = topicLabelDomainService.queryByLabelName(topicLabelBo);
            if (topicLabelBo1 != null) {
                return Result.fail("该标签已存在，不能重复添加");
            }
            topicLabelDomainService.insert(topicLabelBo);
            return Result.ok();
        } catch (Exception e) {
            log.error("TopicLabelController.add.error:{}", e.getMessage(), e);
            return Result.fail("新增标签失败");
        }
    }

    /**
     * @Description: 根据categoryId查询标签
     * @param: topicLabelDTO
     * @return: Result
     */

    @PostMapping("/queryTopicCategory")
    public Result queryTopicCategory(@RequestBody TopicLabelDTO topicLabelDTO) {
        try {
            TopicLabelBo topicLabelBo = TopicLabelDTOConverter.INSTANCE.convertTopicLabelDTOToTopicLabelBo(topicLabelDTO);
            List<TopicLabelDTO> topicLabelDTOS = TopicLabelDTOConverter.INSTANCE.convertTopicLabelListToTopicLabelDTOList(topicLabelDomainService.queryByCategoryId(topicLabelBo));
            return Result.ok(topicLabelDTOS);
        } catch (Exception e) {
            log.error("TopicLabelController.queryTopicCategory.error:{}", e.getMessage(), e);
            return Result.fail("查询标签失败");
        }
    }

    /**
     * @Description: 更新标签
     * @param: topicLabelDTO
     * @return: Result
     */

    @PostMapping("/update")
    public Result update(@RequestBody TopicLabelDTO topicLabelDTO) {
        try {
            TopicLabelBo topicLabelBo = TopicLabelDTOConverter.INSTANCE.convertTopicLabelDTOToTopicLabelBo(topicLabelDTO);
            topicLabelDomainService.update(topicLabelBo);
            return Result.ok();
        } catch (Exception e) {
            log.error("TopicLabelController.update.error:{}", e.getMessage(), e);
            return Result.fail("更新标签失败");
        }
    }

    /**
     * @Description: 删除标签
     * @param: topicLabelDTO
     * @return: Result
     */

    @PostMapping("/delete")
    public Result delete(@RequestBody TopicLabelDTO topicLabelDTO) {
        try {
            TopicLabelBo topicLabelBo = TopicLabelDTOConverter.INSTANCE.convertTopicLabelDTOToTopicLabelBo(topicLabelDTO);
            topicLabelDomainService.delete(topicLabelBo);
            return Result.ok();
        } catch (Exception e) {
            log.error("TopicLabelController.delete.error:{}", e.getMessage(), e);
            return Result.fail("删除标签失败");
        }
    }
}
