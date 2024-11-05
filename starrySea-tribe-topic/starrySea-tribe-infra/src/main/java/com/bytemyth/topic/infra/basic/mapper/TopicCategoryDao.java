package com.bytemyth.topic.infra.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bytemyth.topic.infra.basic.entity.TopicCategory;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
* @author LittleBear
* @description 针对表【topic_category(题目分类)】的数据库操作Mapper
* @createDate 2024-11-05 18:33:40
* @Entity generator.domain.TopicCategory
*/
@Repository
public interface TopicCategoryDao extends BaseMapper<TopicCategory> {

    List<TopicCategory> queryCategory(TopicCategory topicCategory);

    Integer queryTopicCount(Long id);

    int update(TopicCategory topicCategory);
}




