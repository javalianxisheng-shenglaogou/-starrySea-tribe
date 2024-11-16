package com.bytemyth.topic.infra.basic.service.impl;

import com.bytemyth.topic.infra.basic.entity.TopicBrief;
import com.bytemyth.topic.infra.basic.mapper.TopicBriefDao;
import com.bytemyth.topic.infra.basic.service.TopicBriefService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * 简答题(TopicBrief)表服务实现类
 *
 * @author makejava
 * @since 2024-11-15 20:06:47
 */
@Service("topicBriefService")
public class TopicBriefServiceImpl implements TopicBriefService {
    @Resource
    private TopicBriefDao topicBriefDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public TopicBrief queryById(Long id) {
        return this.topicBriefDao.queryById(id);
    }

    /**
     * 新增数据
     *
     * @param topicBrief 实例对象
     * @return 实例对象
     */
    @Override
    public TopicBrief insert(TopicBrief topicBrief) {
        this.topicBriefDao.insert(topicBrief);
        return topicBrief;
    }

    /**
     * 修改数据
     *
     * @param topicBrief 实例对象
     * @return 实例对象
     */
    @Override
    public TopicBrief update(TopicBrief topicBrief) {
        this.topicBriefDao.update(topicBrief);
        return this.queryById(topicBrief.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public boolean deleteById(Long id) {
        return this.topicBriefDao.deleteById(id) > 0;
    }
}
