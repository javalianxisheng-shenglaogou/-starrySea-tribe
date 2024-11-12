package com.bytemyth.topic.domain.service;

import com.bytemyth.topic.domain.entity.TopicLabelBo;

import java.util.List;

public interface TopicLabelDomainService {
    TopicLabelBo queryByLabelName(TopicLabelBo topicLabelBo);

    void insert(TopicLabelBo topicLabelBo);

    List<TopicLabelBo> queryByCategoryId(TopicLabelBo topicLabelBo);

    void update(TopicLabelBo topicLabelBo);

    void delete(TopicLabelBo topicLabelBo);

}
