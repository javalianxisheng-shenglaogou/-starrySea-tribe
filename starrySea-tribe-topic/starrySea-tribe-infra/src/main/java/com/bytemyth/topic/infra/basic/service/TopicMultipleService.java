package com.bytemyth.topic.infra.basic.service;

import com.bytemyth.topic.infra.basic.entity.TopicMultiple;

import java.util.List;

/**
 * 多选题信息表(TopicMultiple)表服务接口
 *
 * @author makejava
 * @since 2024-11-15 20:05:50
 */
public interface TopicMultipleService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    TopicMultiple queryById(Long id);

    /**
     * 新增数据
     *
     * @param topicMultiple 实例对象
     * @return 实例对象
     */
    TopicMultiple insert(TopicMultiple topicMultiple);

    /**
     * 修改数据
     *
     * @param topicMultiple 实例对象
     * @return 实例对象
     */
    TopicMultiple update(TopicMultiple topicMultiple);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(Long id);

    void insertBatch(List<TopicMultiple> topicMultiples);

}
