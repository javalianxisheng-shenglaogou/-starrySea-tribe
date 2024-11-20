package com.bytemyth.topic.infra.basic.service;

import com.bytemyth.topic.infra.basic.entity.TopicInfo;

import java.util.List;

/**
 * 题目信息表(TopicInfo)表服务接口
 *
 * @author makejava
 * @since 2024-11-15 20:01:26
 */
public interface TopicInfoService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    TopicInfo queryById(Long id);

    /**
     * 新增数据
     *
     * @param topicInfo 实例对象
     * @return 实例对象
     */
    Long insert(TopicInfo topicInfo);

    /**
     * 修改数据
     *
     * @param topicInfo 实例对象
     * @return 实例对象
     */
    TopicInfo update(TopicInfo topicInfo);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(Long id);

    List<TopicInfo> queryByCategoryAndByLabelAndDifficult(Long categoryId, Long labelId, Integer subjectDifficult);

}
