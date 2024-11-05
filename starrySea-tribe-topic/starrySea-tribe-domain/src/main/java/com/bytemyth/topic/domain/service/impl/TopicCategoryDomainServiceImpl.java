package com.bytemyth.topic.domain.service.impl;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bytemyth.topic.common.enums.IsDeletedStateEnum;
import com.bytemyth.topic.domain.convert.TopicCategoryConverter;
import com.bytemyth.topic.domain.enetity.TopicCategoryBO;
import com.bytemyth.topic.domain.service.TopicCategoryDomainService;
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
@Service
@Slf4j
public class TopicCategoryDomainServiceImpl extends ServiceImpl<TopicCategoryDao, TopicCategory> implements TopicCategoryDomainService {

    @Resource
    TopicCategoryService topicCategoryService;
    @Override
    public void add(TopicCategoryBO topicCategoryBO) {
        TopicCategory topicCategory = TopicCategoryConverter.INSTANCE.convertToCategory(topicCategoryBO);
        topicCategory.setIsDeleted(IsDeletedStateEnum.UN_DELETED.getCode());
        topicCategoryService.insert(topicCategory);
    }

    @Override
    public List<TopicCategoryBO> queryList(TopicCategoryBO topicCategoryBO) {
        TopicCategory topicCategory = TopicCategoryConverter.INSTANCE.convertToCategory(topicCategoryBO);
        topicCategory.setIsDeleted(IsDeletedStateEnum.UN_DELETED.getCode());
        List<TopicCategory> topicCategoryList = topicCategoryService.queryTopic(topicCategory);
        List<TopicCategoryBO> topicCategoryBOList = TopicCategoryConverter.INSTANCE.convertToCategoryList(topicCategoryList);
        if (log.isInfoEnabled()) {
            log.info("SubjectCategoryController.queryPrimaryCategory.boList:{}",
                    JSON.toJSONString(topicCategoryBOList));
        }
        topicCategoryBOList.forEach(bo -> {
            Integer queryTopicCount = topicCategoryService.queryTopicCount(bo.getId());
            bo.setCount(queryTopicCount);
        });
        return topicCategoryBOList;
    }

    @Override
    public Boolean delete(TopicCategoryBO topicCategoryBO) {
        TopicCategory topicCategory = TopicCategoryConverter.INSTANCE
                .convertToCategory(topicCategoryBO);
        topicCategory.setIsDeleted(IsDeletedStateEnum.DELETED.getCode());
        int delete = topicCategoryService.update(topicCategory);
        return delete>0;
    }

    @Override
    public Boolean update(TopicCategoryBO topicCategoryBO) {
        TopicCategory topicCategory = TopicCategoryConverter.INSTANCE.convertToCategory(topicCategoryBO);
        return this.topicCategoryService.update(topicCategory)>0;
    }

    @Override
    public List<TopicCategoryBO> queryTopicAndLabel(TopicCategoryBO topicCategoryBO) {
        return null;
    }
}




