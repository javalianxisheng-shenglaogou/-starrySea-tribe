package com.bytemyth.topic.infra.basic.service.impl;

import com.bytemyth.topic.infra.basic.entity.TopicRedio;
import com.bytemyth.topic.infra.basic.mapper.TopicRedioDao;
import com.bytemyth.topic.infra.basic.service.TopicRedioService;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.List;

/**
 * 单选题信息表(TopicRedio)表服务实现类
 *
 * @author makejava
 * @since 2024-11-15 20:05:14
 */
@Service("topicRedioService")
public class TopicRedioServiceImpl implements TopicRedioService {
    @Resource
    private TopicRedioDao topicRedioDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public TopicRedio queryById(Long id) {
        return this.topicRedioDao.queryById(id);
    }

    /**
     * 新增数据
     *
     * @param topicRedio 实例对象
     * @return 实例对象
     */
    @Override
    public TopicRedio insert(TopicRedio topicRedio) {
        this.topicRedioDao.insert(topicRedio);
        return topicRedio;
    }

    /**
     * 修改数据
     *
     * @param topicRedio 实例对象
     * @return 实例对象
     */
    @Override
    public TopicRedio update(TopicRedio topicRedio) {
        this.topicRedioDao.update(topicRedio);
        return this.queryById(topicRedio.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public boolean deleteById(Long id) {
        return this.topicRedioDao.deleteById(id) > 0;
    }

    @Override
    public void insertBatch(List<TopicRedio> topicRedios) {
        topicRedioDao.insertBatch(topicRedios);
    }
}
