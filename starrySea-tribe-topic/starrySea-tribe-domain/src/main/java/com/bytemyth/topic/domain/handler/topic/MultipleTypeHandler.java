package com.bytemyth.topic.domain.handler.topic;


import com.bytemyth.topic.common.enums.TopicInfoTypeEnum;
import com.bytemyth.topic.domain.convert.TopicAnswerConverter;
import com.bytemyth.topic.domain.convert.TopicInfoConverter;
import com.bytemyth.topic.domain.entity.TopicAnswerBo;
import com.bytemyth.topic.domain.entity.TopicInfoBo;
import com.bytemyth.topic.infra.basic.entity.TopicInfo;
import com.bytemyth.topic.infra.basic.entity.TopicMultiple;
import com.bytemyth.topic.infra.basic.service.TopicMultipleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.LinkedList;
import java.util.List;

/**
 * @Author: OlderHard
 * @CreateTime: 2024-11-15
 * @Description: 多选题的策略类
 * @Version: 1.0
 */
@Component
public class MultipleTypeHandler implements TopicTypeHandler{

    @Autowired
    private TopicMultipleService topicMultipleService;

    @Override
    public TopicInfoTypeEnum getHandlerType() {
        return TopicInfoTypeEnum.MULTIPLE;
    }

    @Override
    public void add(TopicInfoBo topicInfoBo) {
        if (topicInfoBo==null){
            return ;
        }

        List<TopicMultiple> topicMultiples = new LinkedList<>();

        for (TopicAnswerBo option : topicInfoBo.getOptionList()){
            TopicMultiple topicMultiple = TopicAnswerConverter.INSTANCE.converterAnswerBoTOMultiple(option);
            topicMultiples.add(topicMultiple);
            topicMultiple.setSubjectId(topicInfoBo.getId());
            topicMultiples.add(topicMultiple);
        }
        topicMultipleService.insertBatch(topicMultiples);
    }

    @Override
    public TopicInfoBo query(TopicInfo topicInfo) {
        TopicInfoBo topicInfoBo = TopicInfoConverter.INSTANCE.convertToTopicInfoBo(topicInfo);
        return topicInfoBo;
    }
}
