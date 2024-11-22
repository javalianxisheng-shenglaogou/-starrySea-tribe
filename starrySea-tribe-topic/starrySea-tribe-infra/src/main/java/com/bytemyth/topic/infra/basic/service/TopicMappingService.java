package com.bytemyth.topic.infra.basic.service;

import com.bytemyth.topic.infra.basic.entity.TopicMapping;

import java.util.List;

/**
 * 题目分类关系表(TopicMapping)表服务接口
 *
 * @author makejava
 * @since 2024-11-15 19:58:04
 */
public interface TopicMappingService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    TopicMapping queryById(Long id);

    /**
     * 新增数据
     *
     * @param topicMapping 实例对象
     * @return 实例对象
     */
    TopicMapping insert(TopicMapping topicMapping);

    /**
     * 修改数据
     *
     * @param topicMapping 实例对象
     * @return 实例对象
     */
    TopicMapping update(TopicMapping topicMapping);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(Long id);

    void insertBatch(List<TopicMapping> topicMappings);

    List<TopicMapping> queryBySubjectId(Long id);

}
