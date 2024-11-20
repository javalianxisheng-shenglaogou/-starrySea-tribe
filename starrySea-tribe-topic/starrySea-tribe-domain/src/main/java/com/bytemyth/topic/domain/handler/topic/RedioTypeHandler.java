package com.bytemyth.topic.domain.handler.topic;


import com.bytemyth.topic.common.enums.TopicInfoTypeEnum;
import com.bytemyth.topic.domain.convert.TopicAnswerConverter;
import com.bytemyth.topic.domain.convert.TopicInfoConverter;
import com.bytemyth.topic.domain.entity.TopicAnswerBo;
import com.bytemyth.topic.domain.entity.TopicInfoBo;
import com.bytemyth.topic.infra.basic.entity.TopicInfo;
import com.bytemyth.topic.infra.basic.entity.TopicRedio;
import com.bytemyth.topic.infra.basic.service.TopicRedioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.LinkedList;
import java.util.List;

/**
 * @Author: OlderHard
 * @CreateTime: 2024-11-15
 * @Description: 单选题的策略类
 * @Version: 1.0
 */
@Component
public class RedioTypeHandler implements TopicTypeHandler{

    @Autowired
    private TopicRedioService topicRedioService;

    @Override
    public TopicInfoTypeEnum getHandlerType() {
        return TopicInfoTypeEnum.REDIO;
    }

    @Override
    public void add(TopicInfoBo topicInfoBo) {
        if (topicInfoBo==null){
            return ;
        }
        List<TopicRedio> topicRedios=new LinkedList<>();

        for (TopicAnswerBo option : topicInfoBo.getOptionList()){
            TopicRedio topicRedio = TopicAnswerConverter.INSTANCE.converterAnswerBoTORedio(option);
            topicRedio.setSubjectId(topicInfoBo.getId());
            topicRedios.add(topicRedio);
        }

        topicRedioService.insertBatch(topicRedios);
    }

    @Override
    public TopicInfoBo query(TopicInfo topicInfo) {
        TopicInfoBo topicInfoBo = TopicInfoConverter.INSTANCE.convertToTopicInfoBo(topicInfo);
        return topicInfoBo;
    }
}
