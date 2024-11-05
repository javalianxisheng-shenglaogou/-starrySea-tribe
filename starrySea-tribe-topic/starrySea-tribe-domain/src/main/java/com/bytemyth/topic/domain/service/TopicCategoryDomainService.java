package com.bytemyth.topic.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bytemyth.topic.domain.enetity.TopicCategoryBO;
import com.bytemyth.topic.infra.basic.entity.TopicCategory;

import java.util.List;

/**
* @author LittleBear
* @description 针对表【topic_category(题目分类)】的数据库操作Service
* @createDate 2024-11-05 18:33:40
*/
public interface TopicCategoryDomainService extends IService<TopicCategory> {

    /**
     * 插入单条数据
     */
    void add(TopicCategoryBO topicCategoryBO);

    /**
     * 查询分类大类
     */
    List<TopicCategoryBO> queryList(TopicCategoryBO topicCategoryBO);

    /**
     * 删除分类
     */
    boolean deleteById(TopicCategoryBO topicCategoryBO);

    /**
     * 更新分类
     */
    boolean update(TopicCategoryBO topicCategoryBO);

    /**
     * 查询分类大类及标签
     */
    List<TopicCategoryBO> queryTopicAndLabel(TopicCategoryBO topicCategoryBO);


}
