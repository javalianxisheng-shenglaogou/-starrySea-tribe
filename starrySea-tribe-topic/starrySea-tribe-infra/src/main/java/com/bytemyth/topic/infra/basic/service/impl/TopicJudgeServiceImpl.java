package com.bytemyth.topic.infra.basic.service.impl;

import com.bytemyth.topic.infra.basic.entity.TopicJudge;
import com.bytemyth.topic.infra.basic.mapper.TopicJudgeDao;
import com.bytemyth.topic.infra.basic.service.TopicJudgeService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * 判断题(TopicJudge)表服务实现类
 *
 * @author makejava
 * @since 2024-11-15 20:06:23
 */
@Service("topicJudgeService")
public class TopicJudgeServiceImpl implements TopicJudgeService {
    @Resource
    private TopicJudgeDao topicJudgeDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public TopicJudge queryById(Long id) {
        return this.topicJudgeDao.queryById(id);
    }

    /**
     * 新增数据
     *
     * @param topicJudge 实例对象
     * @return 实例对象
     */
    @Override
    public TopicJudge insert(TopicJudge topicJudge) {
        this.topicJudgeDao.insert(topicJudge);
        return topicJudge;
    }

    /**
     * 修改数据
     *
     * @param topicJudge 实例对象
     * @return 实例对象
     */
    @Override
    public TopicJudge update(TopicJudge topicJudge) {
        this.topicJudgeDao.update(topicJudge);
        return this.queryById(topicJudge.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public boolean deleteById(Long id) {
        return this.topicJudgeDao.deleteById(id) > 0;
    }

    @Override
    public void insertBatch(List<TopicJudge> topicJudges) {
        topicJudgeDao.insertBatch(topicJudges);
    }
}
