package com.bytemyth.topic.application.convert;

import com.bytemyth.topic.application.dto.TopicCategoryDTO;
import com.bytemyth.topic.domain.entity.TopicCategoryBo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
@Mapper
public interface TopicCategoryDTOConverter {
    TopicCategoryDTOConverter INSTANCE = Mappers.getMapper(TopicCategoryDTOConverter.class);

    TopicCategoryBo convertBoToCategory(TopicCategoryDTO topicCategoryDTO);
}
