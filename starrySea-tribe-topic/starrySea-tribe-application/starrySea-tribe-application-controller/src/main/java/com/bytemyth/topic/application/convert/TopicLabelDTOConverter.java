package com.bytemyth.topic.application.convert;

import com.bytemyth.topic.application.dto.TopicLabelDTO;
import com.bytemyth.topic.domain.enetity.TopicLabelBO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author : LittleBear
 * @description :
 * @createDate : 2024/11/8 15:06
 */
@Mapper
public interface TopicLabelDTOConverter {

    TopicLabelDTOConverter INSTANCE = Mappers.getMapper(TopicLabelDTOConverter.class);

    TopicLabelDTO convertToLabelDTO(TopicLabelBO topicLabelBO);

    TopicLabelBO convertToLabelBO(TopicLabelDTO topicLabelDTO);

    List<TopicLabelDTO> convertToLabelListDTO(List<TopicLabelBO> topicLabelBOList);

    List<TopicLabelBO> convertToLabelListBO(List<TopicLabelDTO> topicLabelDTOList);
}
