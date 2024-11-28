package com.bytemyth.topic.infra.basic.service;

import com.bytemyth.topic.common.entity.PageResult;
import com.bytemyth.topic.infra.basic.entity.TopicInfoEs;

public interface TopicEsService {

    boolean insert(TopicInfoEs topicInfoEs);

    PageResult<TopicInfoEs> queryTopicList(TopicInfoEs topicInfoEs);
}
