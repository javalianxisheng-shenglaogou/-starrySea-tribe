package com.bytemyth.topic.infra.basic.service;

import com.bytemyth.topic.infra.basic.entity.TopicJudge;

import java.util.List;

/**
 * 判断题(TopicJudge)表服务接口
 *
 * @author makejava
 * @since 2024-11-15 20:06:23
 */
public interface TopicJudgeService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    TopicJudge queryById(Long id);

    /**
     * 新增数据
     *
     * @param topicJudge 实例对象
     * @return 实例对象
     */
    TopicJudge insert(TopicJudge topicJudge);

    /**
     * 修改数据
     *
     * @param topicJudge 实例对象
     * @return 实例对象
     */
    TopicJudge update(TopicJudge topicJudge);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(Long id);

    void insertBatch(List<TopicJudge> topicJudges);

}
