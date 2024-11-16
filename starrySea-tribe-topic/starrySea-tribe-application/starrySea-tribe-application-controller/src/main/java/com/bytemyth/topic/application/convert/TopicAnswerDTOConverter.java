package com.bytemyth.topic.application.convert;

import com.bytemyth.topic.application.dto.TopicAnswerDTO;
import com.bytemyth.topic.application.dto.TopicInfoDTO;
import com.bytemyth.topic.domain.entity.TopicAnswerBo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface TopicAnswerDTOConverter {
    TopicAnswerDTOConverter INSTANCE = Mappers.getMapper(TopicAnswerDTOConverter.class);

    TopicAnswerDTO covertBoToDTO (TopicAnswerBo topicAnswerBo);
    TopicAnswerBo covertDTOToBo (TopicAnswerDTO topicAnswerDTO);
    List<TopicAnswerDTO> covertBoListToDTO (List<TopicAnswerBo> topicAnswerBoList);
    List<TopicAnswerBo> covertDTOListToBoList (List<TopicAnswerDTO> topicAnswerDTOList);
}
