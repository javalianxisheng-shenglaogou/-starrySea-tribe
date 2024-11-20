package com.bytemyth.topic.domain.convert;

import com.bytemyth.topic.domain.entity.TopicAnswerBo;
import com.bytemyth.topic.infra.basic.entity.TopicBrief;
import com.bytemyth.topic.infra.basic.entity.TopicJudge;
import com.bytemyth.topic.infra.basic.entity.TopicMultiple;
import com.bytemyth.topic.infra.basic.entity.TopicRedio;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface TopicAnswerConverter {
    TopicAnswerConverter INSTANCE = Mappers.getMapper(TopicAnswerConverter.class);

    TopicRedio converterAnswerBoTORedio(TopicAnswerBo topicAnswerBo);
    TopicMultiple converterAnswerBoTOMultiple(TopicAnswerBo topicAnswerBo);
    TopicJudge converterAnswerBoTOJudge(TopicAnswerBo topicAnswerBo);
    TopicBrief converterAnswerBoTOBrief(TopicAnswerBo topicAnswerBo);
}
