package com.bytemyth.topic.infra.basic.service;

import com.bytemyth.topic.infra.basic.entity.TopicCategory;

import java.util.List;

/**
 * 题目分类(TopicCategory)表服务接口
 *
 * @author makejava
 * @since 2024-11-06 10:28:06
 */
public interface TopicCategoryService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    TopicCategory queryById(Long id);

    /**
     * 新增数据
     *
     * @param topicCategory 实例对象
     * @return 实例对象
     */
    TopicCategory insert(TopicCategory topicCategory);

    /**
     * 修改数据
     *
     * @param topicCategory 实例对象
     * @return 实例对象
     */
    void update(TopicCategory topicCategory);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    void deleteById(Long id);

    TopicCategory queryByCategoryName(TopicCategory topicCategory);

    List<TopicCategory> query(TopicCategory topicCategory);

}
