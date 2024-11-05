package com.bytemyth.topic.infra.basic.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bytemyth.topic.infra.basic.entity.TopicCategory;

import java.util.List;

/**
* @author LittleBear
* @description 针对表【topic_category(题目分类)】的数据库操作Service
* @createDate 2024-11-05 18:33:40
*/
public interface TopicCategoryService extends IService<TopicCategory> {

    /**
     * 插入单条数据
     */
    TopicCategory insert(TopicCategory topicCategory);

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    TopicCategory queryById(Long id);

    /**
     * 修改数据
     *
     * @param topicCategory 实例对象
     * @return 实例对象
     */

    int deleteById(TopicCategory topicCategory);

    int update(TopicCategory topicCategory);

    List<TopicCategory> queryTopic(TopicCategory topicCategory);

    Integer queryTopicCount(Long id);
}
