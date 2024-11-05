package com.bytemyth.topic.domain.convert;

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
public interface TopicCategoryConverter {
    TopicCategoryConverter INSTANCE = Mappers.getMapper(TopicCategoryConverter.class);

    TopicCategory convertToCategory(TopicCategoryBO topicCategoryBO);

    List<TopicCategoryBO> convertToCategoryList(List<TopicCategory> topicCategoryList);
}
