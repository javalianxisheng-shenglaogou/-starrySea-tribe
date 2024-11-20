package com.bytemyth.topic.infra.basic.service.impl;

import com.bytemyth.topic.infra.basic.entity.TopicInfo;
import com.bytemyth.topic.infra.basic.mapper.TopicInfoDao;
import com.bytemyth.topic.infra.basic.service.TopicInfoService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * 题目信息表(TopicInfo)表服务实现类
 *
 * @author makejava
 * @since 2024-11-15 20:01:26
 */
@Service("topicInfoService")
public class TopicInfoServiceImpl implements TopicInfoService {
    @Resource
    private TopicInfoDao topicInfoDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public TopicInfo queryById(Long id) {
        return this.topicInfoDao.queryById(id);
    }
    /**
     * 新增数据
     *
     * @param topicInfo 实例对象
     * @return 实例对象
     */
    @Override
    public Long insert(TopicInfo topicInfo) {

        this.topicInfoDao.insert(topicInfo);
        return topicInfo.getId();
    }

    /**
     * 修改数据
     *
     * @param topicInfo 实例对象
     * @return 实例对象
     */
    @Override
    public TopicInfo update(TopicInfo topicInfo) {
        this.topicInfoDao.update(topicInfo);
        return this.queryById(topicInfo.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public boolean deleteById(Long id) {
        return this.topicInfoDao.deleteById(id) > 0;
    }

    @Override
    public List<TopicInfo> queryByCategoryAndByLabelAndDifficult(Long categoryId, Long labelId, Integer subjectDifficult) {
        List<TopicInfo> topicInfos = topicInfoDao.queryByCategoryAndByLabelAndDifficult(categoryId, labelId, subjectDifficult);
        return topicInfos;
    }
}
