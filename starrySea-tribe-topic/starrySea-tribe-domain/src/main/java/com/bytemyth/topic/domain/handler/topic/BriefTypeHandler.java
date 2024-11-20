package com.bytemyth.topic.domain.handler.topic;


import com.bytemyth.topic.common.enums.TopicInfoTypeEnum;
import com.bytemyth.topic.domain.convert.TopicInfoConverter;
import com.bytemyth.topic.domain.entity.TopicInfoBo;
import com.bytemyth.topic.infra.basic.entity.TopicBrief;
import com.bytemyth.topic.infra.basic.entity.TopicInfo;
import com.bytemyth.topic.infra.basic.service.TopicBriefService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @Author: OlderHard
 * @CreateTime: 2024-11-15
 * @Description: 简答题的策略类
 * @Version: 1.0
 */
@Component
public class BriefTypeHandler implements TopicTypeHandler{

    @Autowired
    private TopicBriefService topicBriefService;

    @Override
    public TopicInfoTypeEnum getHandlerType() {
        return TopicInfoTypeEnum.BRIEF;
    }

    @Override
    public void add(TopicInfoBo topicInfoBo) {
        if (topicInfoBo==null){
            return;
        }
        TopicBrief topicBrief = new TopicBrief();
        topicBrief.setSubjectId(topicInfoBo.getId());
        topicBrief.setSubjectAnswer(topicInfoBo.getSubjectAnswer());
        topicBriefService.insert(topicBrief);
    }

    @Override
    public TopicInfoBo query(TopicInfo topicInfo) {
        TopicInfoBo topicInfoBo = TopicInfoConverter.INSTANCE.convertToTopicInfoBo(topicInfo);
        TopicBrief topicBrief = topicBriefService.queryById(topicInfoBo.getId());
        topicInfoBo.setSubjectAnswer(topicBrief.getSubjectAnswer());
        return topicInfoBo;
    }
}
