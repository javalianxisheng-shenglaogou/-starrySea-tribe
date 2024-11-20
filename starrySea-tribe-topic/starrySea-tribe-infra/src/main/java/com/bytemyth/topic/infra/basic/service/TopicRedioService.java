package com.bytemyth.topic.infra.basic.service;

import com.bytemyth.topic.infra.basic.entity.TopicRedio;

import java.util.List;

/**
 * 单选题信息表(TopicRedio)表服务接口
 *
 * @author makejava
 * @since 2024-11-15 20:05:14
 */
public interface TopicRedioService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    TopicRedio queryById(Long id);

    /**
     * 新增数据
     *
     * @param topicRedio 实例对象
     * @return 实例对象
     */
    TopicRedio insert(TopicRedio topicRedio);

    /**
     * 修改数据
     *
     * @param topicRedio 实例对象
     * @return 实例对象
     */
    TopicRedio update(TopicRedio topicRedio);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(Long id);

    void insertBatch(List<TopicRedio> topicRedios);

}
