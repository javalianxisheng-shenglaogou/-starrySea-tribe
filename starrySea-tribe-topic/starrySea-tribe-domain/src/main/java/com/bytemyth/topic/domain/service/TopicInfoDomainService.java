package com.bytemyth.topic.domain.service;

import com.bytemyth.topic.common.entity.PageResult;
import com.bytemyth.topic.domain.entity.TopicAnswerBo;
import com.bytemyth.topic.domain.entity.TopicInfoBo;
import com.bytemyth.topic.infra.basic.entity.TopicInfo;
import com.bytemyth.topic.infra.basic.entity.TopicInfoEs;

public interface TopicInfoDomainService {

    void add(TopicInfoBo topicInfoBo);

    PageResult<TopicInfoBo> getTopicPage(TopicInfoBo topicInfoBo);

    PageResult<TopicInfoBo> query(Long id);

    PageResult<TopicInfoEs> getTopicPageBySearch(TopicInfoBo topicInfoBo);

}
