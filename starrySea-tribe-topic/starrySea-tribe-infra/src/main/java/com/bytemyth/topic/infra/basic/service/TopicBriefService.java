package com.bytemyth.topic.infra.basic.service;

import com.bytemyth.topic.infra.basic.entity.TopicBrief;
/**
 * 简答题(TopicBrief)表服务接口
 *
 * @author makejava
 * @since 2024-11-15 20:06:47
 */
public interface TopicBriefService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    TopicBrief queryById(Long id);

    /**
     * 新增数据
     *
     * @param topicBrief 实例对象
     * @return 实例对象
     */
    TopicBrief insert(TopicBrief topicBrief);

    /**
     * 修改数据
     *
     * @param topicBrief 实例对象
     * @return 实例对象
     */
    TopicBrief update(TopicBrief topicBrief);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(Long id);


}
