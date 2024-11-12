package com.bytemyth.topic.domain.convert;

import com.bytemyth.topic.domain.enetity.TopicLabelBO;
import com.bytemyth.topic.infra.basic.entity.TopicLabel;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author : LittleBear
 * @description :
 * @createDate : 2024/11/8 16:58
 */
@Mapper
public interface TopicLabelConverter {
    TopicLabelConverter INSTANCE = Mappers.getMapper(TopicLabelConverter.class);

    TopicLabel convertToLabel(TopicLabelBO topicLabelBO);

    TopicLabelBO convertToLabelBO(TopicLabel topicLabel);

    List<TopicLabel> convertToLabelList(List<TopicLabelBO> topicLabelBOList);

    List<TopicLabelBO> convertToLabelListBO(List<TopicLabel> topicLabelList);
}
