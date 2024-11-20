package com.bytemyth.topic.application.convert;

import com.bytemyth.topic.application.dto.TopicLabelDTO;
import com.bytemyth.topic.domain.entity.TopicLabelBo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface TopicLabelDTOConverter {
    TopicLabelDTOConverter INSTANCE = Mappers.getMapper(TopicLabelDTOConverter.class);
    TopicLabelBo convertTopicLabelDTOToTopicLabelBo(TopicLabelDTO topicLabelDTO);
    TopicLabelDTO convertTopicLabelToTopicLabelDTO(TopicLabelBo topicLabelBo);
    List<TopicLabelDTO> convertTopicLabelListToTopicLabelDTOList(List<TopicLabelBo> topicLabelBoList);
}
