package com.bytemyth.topic.infra.basic.service.impl;

import com.bytemyth.topic.infra.basic.entity.TopicLabel;
import com.bytemyth.topic.infra.basic.mapper.TopicLabelDao;
import com.bytemyth.topic.infra.basic.service.TopicLabelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bytemyth.topic.infra.basic.entity.TopicCategory;
import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 题目标签表(TopicLabel)表服务实现类
 *
 * @author makejava
 * @since 2024-11-12 16:00:27
 */
@Service("topicLabelService")
public class TopicLabelServiceImpl implements TopicLabelService {
    @Resource
    private TopicLabelDao topicLabelDao;
    @Autowired
    private TopicCategoryServiceImpl topicCategoryService;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public TopicLabel queryById(Long id) {
        return this.topicLabelDao.queryById(id);
    }

    /**
     * 新增数据
     *
     * @param topicLabel 实例对象
     * @return 实例对象
     */
    @Override
    public TopicLabel insert(TopicLabel topicLabel) {
        this.topicLabelDao.insert(topicLabel);
        return topicLabel;
    }

    /**
     * 修改数据
     *
     * @param topicLabel 实例对象
     * @return 实例对象
     */
    @Override
    public TopicLabel update(TopicLabel topicLabel) {
        this.topicLabelDao.update(topicLabel);
        return this.queryById(topicLabel.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public boolean deleteById(Long id) {
        return this.topicLabelDao.deleteById(id) > 0;
    }

    @Override
    public TopicLabel queryByLabelName(TopicLabel topicLabel) {
        return topicLabelDao.queryByLabelName(topicLabel);
    }

    @Override
    public List<TopicLabel> queryByCategoryId(Long categoryId) {
        return topicLabelDao.queryByCategoryId(categoryId);
    }

    @Override
    public List<TopicLabel> queryByIdBatch(List<Long> labelIdList) {
        return topicLabelDao.queryByIdBatch(labelIdList);
    }
}
