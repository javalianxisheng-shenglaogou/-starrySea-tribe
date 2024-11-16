package com.bytemyth.topic.domain.convert;

import com.bytemyth.topic.domain.entity.TopicInfoBo;
import com.bytemyth.topic.infra.basic.entity.TopicInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface TopicInfoConverter {
    TopicInfoConverter INSTANCE = Mappers.getMapper(TopicInfoConverter.class);

    TopicInfo convertTopicInfoBoToTopicInfo(TopicInfoBo topicInfoBo);
    TopicInfoBo convertToTopicInfoBo(TopicInfo topicInfo);
    List<TopicInfoBo> convertToTopicInfoBoList(List<TopicInfo> topicInfoList);
}
