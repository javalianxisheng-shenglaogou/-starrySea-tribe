package com.bytemyth.topic.infra.basic.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bytemyth.topic.infra.basic.entity.TopicCategory;
import com.bytemyth.topic.infra.basic.entity.TopicLabel;

import java.util.List;

/**
* @author LittleBear
* @description 针对表【topic_label(题目标签表)】的数据库操作Service
* @createDate 2024-11-07 16:05:49
*/
public interface TopicLabelService extends IService<TopicLabel> {


    /**
     * 插入单条数据
     */
    TopicLabel insert(TopicLabel topicLabel);

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    TopicLabel queryById(Long id);

    /**
     * 修改数据
     *
     * @param topicCategory 实例对象
     * @return 实例对象
     */

    int deleteById(TopicLabel topicLabel);

    int update(TopicLabel topicLabel);

    List<TopicLabel> queryLabel(TopicLabel topicLabel);

    Integer queryTopicCount(Long id);

}
