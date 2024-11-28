package com.bytemyth.topic.infra.basic.service.impl;

import com.bytemyth.topic.infra.basic.entity.TopicMapping;
import com.bytemyth.topic.infra.basic.mapper.TopicMappingDao;
import com.bytemyth.topic.infra.basic.service.TopicMappingService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * 题目分类关系表(TopicMapping)表服务实现类
 *
 * @author makejava
 * @since 2024-11-15 19:58:04
 */
@Service("topicMappingService")
public class TopicMappingServiceImpl implements TopicMappingService {
    @Resource
    private TopicMappingDao topicMappingDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public TopicMapping queryById(Long id) {
        return this.topicMappingDao.queryById(id);
    }

    /**
     * 新增数据
     *
     * @param topicMapping 实例对象
     * @return 实例对象
     */
    @Override
    public TopicMapping insert(TopicMapping topicMapping) {
        this.topicMappingDao.insert(topicMapping);
        return topicMapping;
    }

    /**
     * 修改数据
     *
     * @param topicMapping 实例对象
     * @return 实例对象
     */
    @Override
    public TopicMapping update(TopicMapping topicMapping) {
        this.topicMappingDao.update(topicMapping);
        return this.queryById(topicMapping.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public boolean deleteById(Long id) {
        return this.topicMappingDao.deleteById(id) > 0;
    }

    @Override
    public void insertBatch(List<TopicMapping> topicMappings) {
        topicMappingDao.insertBatch(topicMappings);
    }

    @Override
    public List<TopicMapping> queryBySubjectId(Long subjectId) {
        List<TopicMapping> list = topicMappingDao.queryBySubjectId(subjectId);
        return list;
    }
}
