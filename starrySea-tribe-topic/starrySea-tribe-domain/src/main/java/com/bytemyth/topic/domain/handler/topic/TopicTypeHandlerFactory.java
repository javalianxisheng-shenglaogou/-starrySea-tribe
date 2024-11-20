package com.bytemyth.topic.domain.handler.topic;


import com.alibaba.druid.support.json.JSONUtils;
import com.bytemyth.topic.common.enums.TopicInfoTypeEnum;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author: OlderHard
 * @CreateTime: 2024-11-15
 * @Description: 题目类型工厂
 * @Version: 1.0
 */

@Component
public class TopicTypeHandlerFactory implements InitializingBean {

    @Resource
    private List<TopicTypeHandler> topicTypeHandlers;

    private Map<TopicInfoTypeEnum,TopicTypeHandler> topicTypeHandlerMap=new HashMap<>();

    public TopicTypeHandler getHandler(int topicType){
        TopicInfoTypeEnum topicInfoTypeEnum = TopicInfoTypeEnum.getByCode(topicType);
        return topicTypeHandlerMap.get(topicInfoTypeEnum);
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        for (TopicTypeHandler topicTypeHandler : topicTypeHandlers) {
            topicTypeHandlerMap.put(topicTypeHandler.getHandlerType(),topicTypeHandler);
        }
    }
}
