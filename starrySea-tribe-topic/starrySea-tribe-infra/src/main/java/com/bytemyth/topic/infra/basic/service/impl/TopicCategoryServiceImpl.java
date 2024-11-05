package com.bytemyth.topic.infra.basic.service.impl;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bytemyth.topic.infra.basic.entity.TopicCategory;
import com.bytemyth.topic.infra.basic.mapper.TopicCategoryDao;
import com.bytemyth.topic.infra.basic.service.TopicCategoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
* @author LittleBear
* @description 针对表【topic_category(题目分类)】的数据库操作Service实现
* @createDate 2024-11-05 18:33:40
*/
@Service("TopicCategoryService")
@Slf4j
public class TopicCategoryServiceImpl extends ServiceImpl<TopicCategoryDao, TopicCategory> implements TopicCategoryService {

    @Resource
    private TopicCategoryDao topicCategoryDao;

    /*
     * 添加数据
     *
     * @Param [com.bytemyth.topic.infra.basic.entity.TopicCategory]
     * @Return TopicCategory
     * @Author LittleBear
     * @Date 2024/11/5 20:45
     **/
    @Override
    public TopicCategory insert(TopicCategory topicCategory) {
        if(log.isInfoEnabled()){
            log.info("TopicCategoryController.add.topicCategory:{}", JSON.toJSONString(topicCategory));
        }
        this.topicCategoryDao.insert(topicCategory);
        return topicCategory;
    }

    @Override
    public TopicCategory queryById(Long id) {
        return this.topicCategoryDao.selectById(id);
    }

    @Override
    public int deleteById(TopicCategory topicCategory) {
        return topicCategoryDao.update(topicCategory);
    }

    @Override
    public int update(TopicCategory topicCategory) {
        return this.topicCategoryDao.update(topicCategory);
    }

    @Override
    public List<TopicCategory> queryTopic(TopicCategory topicCategory) {
        return this.topicCategoryDao.queryCategory(topicCategory);
    }

    @Override
    public Integer queryTopicCount(Long id) {
        return this.topicCategoryDao.queryTopicCount(id);
    }
}




