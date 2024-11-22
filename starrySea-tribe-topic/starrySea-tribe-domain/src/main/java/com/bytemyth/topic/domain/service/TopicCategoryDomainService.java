package com.bytemyth.topic.domain.service;

import com.bytemyth.topic.domain.entity.TopicCategoryBo;

import java.util.List;

public interface TopicCategoryDomainService {

    void add(TopicCategoryBo topicCategoryBo);

    TopicCategoryBo queryByCategoryName(TopicCategoryBo topicCategoryBo);

    List<TopicCategoryBo> query(TopicCategoryBo topicCategoryBo);

    void update(TopicCategoryBo topicCategoryBo);

    void deleteById(Long id);

    List<TopicCategoryBo> queryCategoryAndLabel(TopicCategoryBo topicCategoryBo);

}
