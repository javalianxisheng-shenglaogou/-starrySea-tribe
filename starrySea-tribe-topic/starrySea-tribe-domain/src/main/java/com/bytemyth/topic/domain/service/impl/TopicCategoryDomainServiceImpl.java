package com.bytemyth.topic.domain.service.impl;


import com.bytemyth.topic.domain.convert.TopicCategoryConverter;
import com.bytemyth.topic.domain.entity.TopicCategoryBo;
import com.bytemyth.topic.domain.service.TopicCategoryDomainService;
import com.bytemyth.topic.infra.basic.entity.TopicCategory;
import com.bytemyth.topic.infra.basic.service.TopicCategoryService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @Author: OlderHard
 * @CreateTime: 2024-11-06
 * @Description:
 * @Version: 1.0
 */
@Service
public class TopicCategoryDomainServiceImpl implements TopicCategoryDomainService {

    @Resource
    private TopicCategoryService topicCategoryService;


    @Override
    public void add(TopicCategoryBo topicCategoryBo) {
        TopicCategory topicCategory = TopicCategoryConverter.INSTANCE.convertBoToCategory(topicCategoryBo);
        topicCategoryService.insert(topicCategory);
    }
}
