package com.bytemyth.topic.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bytemyth.topic.common.enums.IsDeletedStateEnum;
import com.bytemyth.topic.domain.convert.TopicLabelConverter;
import com.bytemyth.topic.domain.enetity.TopicCategoryBO;
import com.bytemyth.topic.domain.enetity.TopicLabelBO;
import com.bytemyth.topic.domain.service.TopicLabelDomainService;
import com.bytemyth.topic.infra.basic.entity.TopicLabel;
import com.bytemyth.topic.infra.basic.mapper.TopicLabelDao;
import com.bytemyth.topic.infra.basic.service.TopicLabelService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author : LittleBear
 * @description :
 * @createDate : 2024/11/7 17:12
 */
@Service
@Slf4j
public class TopicLabelDomainImpl extends ServiceImpl<TopicLabelDao, TopicLabel> implements TopicLabelDomainService {

    @Resource
    private TopicLabelService topicLabelService;

    @Override
    public void add(TopicLabelBO topicLabelBO) {
        TopicLabel topicLabel = TopicLabelConverter.INSTANCE.convertToLabel(topicLabelBO);
        System.out.println(topicLabel);
        topicLabel.setIsDeleted(IsDeletedStateEnum.UN_DELETED.getCode());
        topicLabelService.insert(topicLabel);
    }

    @Override
    public List<TopicLabelBO> queryList(TopicLabelBO topicLabelBO) {
        TopicLabel topicLabel = TopicLabelConverter.INSTANCE.convertToLabel(topicLabelBO);
        List<TopicLabel> topicLabelList = topicLabelService.queryLabel(topicLabel);
        return TopicLabelConverter.INSTANCE.convertToLabelListBO(topicLabelList);
    }

    @Override
    public Boolean delete(TopicLabelBO topicLabelBO) {
        TopicLabel topicLabel = TopicLabelConverter.INSTANCE.convertToLabel(topicLabelBO);
        topicLabel.setIsDeleted(IsDeletedStateEnum.DELETED.getCode());
        int deleteById = topicLabelService.deleteById(topicLabel);
        return deleteById > 0;
    }

    @Override
    public Boolean update(TopicLabelBO topicLabelBO) {
        TopicLabel topicLabel = TopicLabelConverter.INSTANCE.convertToLabel(topicLabelBO);
        int update = topicLabelService.update(topicLabel);
        return update > 0;
    }

    @Override
    public List<TopicCategoryBO> queryTopicAndLabel(TopicLabelBO topicLabelBO) {
        return null;
    }
}
