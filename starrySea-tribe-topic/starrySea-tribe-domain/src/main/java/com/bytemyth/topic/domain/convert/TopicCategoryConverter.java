package com.bytemyth.topic.domain.convert;

import com.bytemyth.topic.domain.entity.TopicCategoryBo;
import com.bytemyth.topic.infra.basic.entity.TopicCategory;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface TopicCategoryConverter {
    TopicCategoryConverter INSTANCE = Mappers.getMapper(TopicCategoryConverter.class);

    TopicCategory convertBoToCategory(TopicCategoryBo topicCategoryBo);
    TopicCategoryBo convertCategoryToBo(TopicCategory category);
    List<TopicCategoryBo> convertCategoryListToBoList(List<TopicCategory> categoryList);
}
