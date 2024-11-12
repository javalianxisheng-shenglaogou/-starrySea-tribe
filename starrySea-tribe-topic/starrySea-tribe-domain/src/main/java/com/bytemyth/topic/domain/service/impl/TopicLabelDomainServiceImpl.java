package com.bytemyth.topic.domain.service.impl;


import com.bytemyth.topic.domain.convert.TopicLabelConverter;
import com.bytemyth.topic.domain.entity.TopicLabelBo;
import com.bytemyth.topic.domain.service.TopicLabelDomainService;
import com.bytemyth.topic.infra.basic.entity.TopicLabel;
import com.bytemyth.topic.infra.basic.service.TopicLabelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Author: OlderHard
 * @CreateTime: 2024-11-12
 * @Description:
 * @Version: 1.0
 */
@Service
public class TopicLabelDomainServiceImpl implements TopicLabelDomainService {

    @Autowired
    private TopicLabelService topicLabelService;

    @Override
    public TopicLabelBo queryByLabelName(TopicLabelBo topicLabelBo) {
        TopicLabel topicLabel = TopicLabelConverter.INSTANCE.topicLabelBoToTopicLabel(topicLabelBo);
        return TopicLabelConverter.INSTANCE.topicLabelToTopicLabelBo(topicLabelService.queryByLabelName(topicLabel));
    }

    @Override
    public void insert(TopicLabelBo topicLabelBo) {
        TopicLabel topicLabel = TopicLabelConverter.INSTANCE.topicLabelBoToTopicLabel(topicLabelBo);
        topicLabelService.insert(topicLabel);
    }

    @Override
    public List<TopicLabelBo> queryByCategoryId(TopicLabelBo topicLabelBo) {
        TopicLabel topicLabel = TopicLabelConverter.INSTANCE.topicLabelBoToTopicLabel(topicLabelBo);
        List<TopicLabel> topicLabels=topicLabelService.queryByCategoryId(topicLabel);
        return TopicLabelConverter.INSTANCE.topicLabelBoListToTopicLabelBoList(topicLabels);
    }

    @Override
    public void update(TopicLabelBo topicLabelBo) {
        TopicLabel topicLabel = TopicLabelConverter.INSTANCE.topicLabelBoToTopicLabel(topicLabelBo);
        topicLabelService.update(topicLabel);
    }

    @Override
    public void delete(TopicLabelBo topicLabelBo) {
        TopicLabel topicLabel = TopicLabelConverter.INSTANCE.topicLabelBoToTopicLabel(topicLabelBo);
        topicLabel.setIsDeleted(1);
        topicLabelService.update(topicLabel);
    }
}
