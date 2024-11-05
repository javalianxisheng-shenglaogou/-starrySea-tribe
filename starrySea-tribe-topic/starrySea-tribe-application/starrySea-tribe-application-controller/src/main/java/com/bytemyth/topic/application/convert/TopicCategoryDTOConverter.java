package com.bytemyth.topic.application.convert;

import com.bytemyth.topic.application.dto.TopicCategoryDTO;
import com.bytemyth.topic.domain.enetity.TopicCategoryBO;
import com.bytemyth.topic.infra.basic.entity.TopicCategory;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author : LittleBear
 * @description :
 * @createDate : 2024/11/5 20:18
 */
@Mapper
public interface TopicCategoryDTOConverter {
    TopicCategoryDTOConverter INSTANCE = Mappers.getMapper(TopicCategoryDTOConverter.class);

    TopicCategoryBO convertToCategoryBO(TopicCategoryDTO topicCategoryDTO);

    TopicCategoryDTO convertToCategoryDTO(TopicCategoryBO topicCategoryBO);

    List<TopicCategoryDTO> convertToCategoryListDTO(List<TopicCategoryBO> topicCategoryBOList);
}
