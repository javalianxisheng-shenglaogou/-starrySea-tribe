package com.bytemyth.topic.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bytemyth.topic.domain.enetity.TopicCategoryBO;
import com.bytemyth.topic.domain.enetity.TopicLabelBO;
import com.bytemyth.topic.infra.basic.entity.TopicLabel;

import java.util.List;

/*
 * 
 * @Param 
 * @Return null
 * @Author LittleBear
 * @Date 2024/11/7 20:46
 **/
public interface TopicLabelDomainService extends IService<TopicLabel> {

    /**
     * 插入单条数据
     */
    void add(TopicLabelBO topicLabelBO);

    /**
     * 查询标签列表
     */
    List<TopicLabelBO> queryList(TopicLabelBO topicLabelBO);

    /**
     * 删除标签
     */
    Boolean delete(TopicLabelBO topicLabelBO);

    /**
     * 更新标签信息
     */
    Boolean update(TopicLabelBO topicLabelBO);

    /**
     * 查询分类大类及标签
     */
    List<TopicCategoryBO> queryTopicAndLabel(TopicLabelBO topicLabelBO);
}
