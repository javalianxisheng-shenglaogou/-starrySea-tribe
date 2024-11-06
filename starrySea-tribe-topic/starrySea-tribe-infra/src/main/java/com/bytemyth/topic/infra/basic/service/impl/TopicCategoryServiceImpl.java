package com.bytemyth.topic.infra.basic.service.impl;

import com.bytemyth.topic.infra.basic.entity.TopicCategory;
import com.bytemyth.topic.infra.basic.mapper.TopicCategoryDao;
import com.bytemyth.topic.infra.basic.service.TopicCategoryService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * 题目分类(TopicCategory)表服务实现类
 *
 * @author makejava
 * @since 2024-11-06 10:28:07
 */
@Service("topicCategoryService")
public class TopicCategoryServiceImpl implements TopicCategoryService {
    @Resource
    private TopicCategoryDao topicCategoryDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public TopicCategory queryById(Long id) {
        return this.topicCategoryDao.queryById(id);
    }

    /**
     * 新增数据
     *
     * @param topicCategory 实例对象
     * @return 实例对象
     */
    @Override
    public TopicCategory insert(TopicCategory topicCategory) {
        this.topicCategoryDao.insert(topicCategory);
        return topicCategory;
    }

    /**
     * 修改数据
     *
     * @param topicCategory 实例对象
     * @return 实例对象
     */
    @Override
    public TopicCategory update(TopicCategory topicCategory) {
        int update = this.topicCategoryDao.update(topicCategory);
        return topicCategory;
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public boolean deleteById(Long id) {
        return this.topicCategoryDao.deleteById(id) > 0;
    }
}
