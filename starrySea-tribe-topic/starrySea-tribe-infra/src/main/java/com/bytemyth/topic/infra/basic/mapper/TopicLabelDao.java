package com.bytemyth.topic.infra.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bytemyth.topic.infra.basic.entity.TopicCategory;
import com.bytemyth.topic.infra.basic.entity.TopicLabel;

import java.util.List;

/**
* @author LittleBear
* @description 针对表【topic_label(题目标签表)】的数据库操作Mapper
* @createDate 2024-11-07 16:05:49
* @Entity generator.domain.TopicLabel
*/
public interface TopicLabelDao extends BaseMapper<TopicLabel> {
    List<TopicLabel> queryLabel(TopicLabel topicLabel);

}




