package com.bytemyth.topic.domain.convert;

import com.bytemyth.topic.domain.entity.TopicLabelBo;
import com.bytemyth.topic.infra.basic.entity.TopicLabel;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface TopicLabelConverter {
    TopicLabelConverter INSTANCE = Mappers.getMapper(TopicLabelConverter.class);
    TopicLabel topicLabelBoToTopicLabel(TopicLabelBo topicLabelBo);
    TopicLabelBo topicLabelToTopicLabelBo(TopicLabel topicLabel);
    List<TopicLabelBo> topicLabelBoListToTopicLabelBoList(List<TopicLabel> topicLabels);
}
