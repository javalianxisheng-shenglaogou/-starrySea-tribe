package com.bytemyth.topic.infra.basic.service.impl;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bytemyth.topic.infra.basic.entity.TopicLabel;
import com.bytemyth.topic.infra.basic.mapper.TopicLabelDao;
import com.bytemyth.topic.infra.basic.service.TopicLabelService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
* @author LittleBear
* @description 针对表【topic_label(题目标签表)】的数据库操作Service实现
* @createDate 2024-11-07 16:05:49
*/
@Service
@Slf4j
public class TopicLabelServiceImpl extends ServiceImpl<TopicLabelDao, TopicLabel>
    implements TopicLabelService {
    @Resource
    private TopicLabelDao topicLabelDao;

    @Override
    public TopicLabel insert(TopicLabel topicLabel) {
        this.topicLabelDao.insert(topicLabel);
        return topicLabel;
    }

    @Override
    public TopicLabel queryById(Long id) {
        return null;
    }

    @Override
    public int deleteById(TopicLabel topicLabel) {
        return this.topicLabelDao.updateById(topicLabel);
    }

    @Override
    public int update(TopicLabel topicLabel) {
        return this.topicLabelDao.updateById(topicLabel);
    }

    @Override
    public List<TopicLabel> queryLabel(TopicLabel topicLabel) {
        return this.topicLabelDao.queryLabel(topicLabel);
    }

    @Override
    public Integer queryTopicCount(Long id) {
        return null;
    }
}




