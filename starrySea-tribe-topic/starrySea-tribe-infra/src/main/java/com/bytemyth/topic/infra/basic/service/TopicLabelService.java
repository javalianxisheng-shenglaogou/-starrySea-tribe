package com.bytemyth.topic.infra.basic.service;

import com.bytemyth.topic.infra.basic.entity.TopicLabel;

import java.util.List;

/**
 * 题目标签表(TopicLabel)表服务接口
 *
 * @author makejava
 * @since 2024-11-12 16:00:27
 */
public interface TopicLabelService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    TopicLabel queryById(Long id);

    /**
     * 新增数据
     *
     * @param topicLabel 实例对象
     * @return 实例对象
     */
    TopicLabel insert(TopicLabel topicLabel);

    /**
     * 修改数据
     *
     * @param topicLabel 实例对象
     * @return 实例对象
     */
    TopicLabel update(TopicLabel topicLabel);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(Long id);

    TopicLabel queryByLabelName(TopicLabel topicLabel);

    List<TopicLabel> queryByCategoryId(Long categoryId);

    List<TopicLabel> queryByIdBatch(List<Long> labelIdList);

}
