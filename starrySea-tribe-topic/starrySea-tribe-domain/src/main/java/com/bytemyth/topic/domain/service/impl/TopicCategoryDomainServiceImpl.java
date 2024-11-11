package com.bytemyth.topic.domain.service.impl;


import com.bytemyth.topic.domain.convert.TopicCategoryConverter;
import com.bytemyth.topic.domain.entity.TopicCategoryBo;
import com.bytemyth.topic.domain.service.TopicCategoryDomainService;
import com.bytemyth.topic.infra.basic.entity.TopicCategory;
import com.bytemyth.topic.infra.basic.service.TopicCategoryService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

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

    @Override
    public TopicCategoryBo queryByCategoryName(TopicCategoryBo topicCategoryBo) {
        TopicCategory topicCategory = TopicCategoryConverter.INSTANCE.convertBoToCategory(topicCategoryBo);
        TopicCategory topicCategory1=topicCategoryService.queryByCategoryName(topicCategory);
        System.out.println(topicCategory1);
        if (topicCategory1!=null && topicCategory1.getIsDeleted()==1) return null;
        return TopicCategoryConverter.INSTANCE.convertCategoryToBo(topicCategory1);
    }

    @Override
    public List<TopicCategoryBo> query(TopicCategoryBo topicCategoryBo) {
        TopicCategory topicCategory = TopicCategoryConverter.INSTANCE.convertBoToCategory(topicCategoryBo);
        List<TopicCategory> topicCategories=topicCategoryService.query(topicCategory);
        return TopicCategoryConverter.INSTANCE.convertCategoryListToBoList(topicCategories);
    }

    @Override
    public void update(TopicCategoryBo topicCategoryBo) {
        TopicCategory topicCategory = TopicCategoryConverter.INSTANCE.convertBoToCategory(topicCategoryBo);
        topicCategoryService.update(topicCategory);
    }

    @Override
    public void deleteById(Long id) {
        topicCategoryService.deleteById(id);
    }
}
