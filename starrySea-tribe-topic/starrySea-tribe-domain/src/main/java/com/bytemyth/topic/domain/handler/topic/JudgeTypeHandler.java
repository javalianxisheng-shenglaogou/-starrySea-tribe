package com.bytemyth.topic.domain.handler.topic;


import com.bytemyth.topic.common.enums.TopicInfoTypeEnum;
import com.bytemyth.topic.domain.convert.TopicAnswerConverter;
import com.bytemyth.topic.domain.convert.TopicInfoConverter;
import com.bytemyth.topic.domain.entity.TopicAnswerBo;
import com.bytemyth.topic.domain.entity.TopicInfoBo;
import com.bytemyth.topic.infra.basic.entity.TopicInfo;
import com.bytemyth.topic.infra.basic.entity.TopicJudge;
import com.bytemyth.topic.infra.basic.service.TopicJudgeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.LinkedList;
import java.util.List;

/**
 * @Author: OlderHard
 * @CreateTime: 2024-11-15
 * @Description: 判断题的策略类
 * @Version: 1.0
 */
@Component
public class JudgeTypeHandler implements TopicTypeHandler{

    @Autowired
    private TopicJudgeService topicJudgeService;

    @Override
    public TopicInfoTypeEnum getHandlerType() {
        return TopicInfoTypeEnum.JUDGE;
    }

    @Override
    public void add(TopicInfoBo topicInfoBo) {
        if (topicInfoBo==null){
            return ;
        }

        List<TopicJudge> topicJudges = new LinkedList<>();

        for (TopicAnswerBo option : topicInfoBo.getOptionList()){
            TopicJudge topicJudge = TopicAnswerConverter.INSTANCE.converterAnswerBoTOJudge(option);
            topicJudge.setSubjectId(topicInfoBo.getId());
            topicJudges.add(topicJudge);
        }
        topicJudgeService.insertBatch(topicJudges);
    }

    @Override
    public TopicInfoBo query(TopicInfo topicInfo) {
        TopicInfoBo topicInfoBo = TopicInfoConverter.INSTANCE.convertToTopicInfoBo(topicInfo);
        return topicInfoBo;
    }
}
