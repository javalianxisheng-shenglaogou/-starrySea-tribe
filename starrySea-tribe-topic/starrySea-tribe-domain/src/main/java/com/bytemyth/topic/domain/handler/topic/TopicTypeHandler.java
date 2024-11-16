package com.bytemyth.topic.domain.handler.topic;

import com.bytemyth.topic.common.enums.TopicInfoTypeEnum;
import com.bytemyth.topic.domain.entity.TopicInfoBo;
import com.bytemyth.topic.infra.basic.entity.TopicInfo;

public interface TopicTypeHandler {

    TopicInfoTypeEnum getHandlerType();

    void add(TopicInfoBo topicInfoBo);

    TopicInfoBo query(TopicInfo topicInfo);
}
