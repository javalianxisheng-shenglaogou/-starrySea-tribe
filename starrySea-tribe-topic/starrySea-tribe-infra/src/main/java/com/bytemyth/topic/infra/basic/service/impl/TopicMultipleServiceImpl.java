package com.bytemyth.topic.infra.basic.service.impl;

import com.bytemyth.topic.infra.basic.entity.TopicMultiple;
import com.bytemyth.topic.infra.basic.mapper.TopicMultipleDao;
import com.bytemyth.topic.infra.basic.service.TopicMultipleService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * 多选题信息表(TopicMultiple)表服务实现类
 *
 * @author makejava
 * @since 2024-11-15 20:05:50
 */
@Service("topicMultipleService")
public class TopicMultipleServiceImpl implements TopicMultipleService {
    @Resource
    private TopicMultipleDao topicMultipleDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public TopicMultiple queryById(Long id) {
        return this.topicMultipleDao.queryById(id);
    }

    /**
     * 新增数据
     *
     * @param topicMultiple 实例对象
     * @return 实例对象
     */
    @Override
    public TopicMultiple insert(TopicMultiple topicMultiple) {
        this.topicMultipleDao.insert(topicMultiple);
        return topicMultiple;
    }

    /**
     * 修改数据
     *
     * @param topicMultiple 实例对象
     * @return 实例对象
     */
    @Override
    public TopicMultiple update(TopicMultiple topicMultiple) {
        this.topicMultipleDao.update(topicMultiple);
        return this.queryById(topicMultiple.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public boolean deleteById(Long id) {
        return this.topicMultipleDao.deleteById(id) > 0;
    }

    @Override
    public void insertBatch(List<TopicMultiple> topicMultiples) {
        topicMultipleDao.insertBatch(topicMultiples);
    }
}
