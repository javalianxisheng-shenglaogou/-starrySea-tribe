package com.bytemyth.topic.domain.service.impl;


import com.bytemyth.topic.common.entity.PageResult;
import com.bytemyth.topic.common.util.IdWorkerUtil;
import com.bytemyth.topic.domain.convert.TopicInfoConverter;
import com.bytemyth.topic.domain.entity.TopicAnswerBo;
import com.bytemyth.topic.domain.entity.TopicInfoBo;
import com.bytemyth.topic.domain.handler.topic.TopicTypeHandler;
import com.bytemyth.topic.domain.handler.topic.TopicTypeHandlerFactory;
import com.bytemyth.topic.domain.service.TopicInfoDomainService;
import com.bytemyth.topic.infra.basic.entity.TopicInfo;
import com.bytemyth.topic.infra.basic.entity.TopicInfoEs;
import com.bytemyth.topic.infra.basic.entity.TopicMapping;
import com.bytemyth.topic.infra.basic.service.TopicEsService;
import com.bytemyth.topic.infra.basic.service.TopicInfoService;
import com.bytemyth.topic.infra.basic.service.TopicMappingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.LinkedList;
import java.util.List;

/**
 * @Author: OlderHard
 * @CreateTime: 2024-11-15
 * @Description: 题目
 * @Version: 1.0
 */

@Service
public class TopicInfoDomainServiceImpl implements TopicInfoDomainService {

    @Autowired
    private TopicTypeHandlerFactory topicTypeHandlerFactory;

    @Autowired
    private TopicInfoService topicInfoService;

    @Autowired
    private TopicMappingService topicMappingService;

    @Autowired
    private TopicEsService topicEsService;

    @Override
    public void add(TopicInfoBo topicInfoBo) {

        TopicInfo topicInfo = TopicInfoConverter.INSTANCE.convertTopicInfoBoToTopicInfo(topicInfoBo);
        Long insertId = topicInfoService.insert(topicInfo);
        topicInfoBo.setId(insertId);
        TopicTypeHandler handler = topicTypeHandlerFactory.getHandler(topicInfoBo.getSubjectType());
        handler.add(topicInfoBo);

        List<Long> categoryIds = topicInfoBo.getCategoryIds();
        List<Long> labelIds = topicInfoBo.getLabelIds();
        List<TopicMapping> topicMappings = new LinkedList<>();
        for (Long categoryId : categoryIds) {
            for (Long labelId : labelIds) {
                TopicMapping topicMapping = new TopicMapping();
                topicMapping.setCategoryId(categoryId);
                topicMapping.setLabelId(labelId);
                topicMapping.setSubjectId(topicInfoBo.getId());
                topicMappings.add(topicMapping);
            }
        }
        topicMappingService.insertBatch(topicMappings);

        // 同步到es
        TopicInfoEs topicInfoEs = new TopicInfoEs();
        topicInfoEs.setDocId(new IdWorkerUtil(1, 1, 1).nextId());
        topicInfoEs.setSubjectId(topicInfoBo.getId());
        topicInfoEs.setSubjectAnswer(topicInfoBo.getSubjectAnswer());
        topicInfoEs.setCreateTime(new Date().getTime());
        topicInfoEs.setCreateUser("星海");
        topicInfoEs.setSubjectName(topicInfoBo.getSubjectName());
        topicInfoEs.setSubjectType(topicInfoBo.getSubjectType());
        topicEsService.insert(topicInfoEs);
    }

    @Override
    public PageResult<TopicInfoBo> getTopicPage(TopicInfoBo topicInfoBo) {
        PageResult<TopicInfoBo> topicInfoBoPageResult = new PageResult<>();
        topicInfoBoPageResult.setPageNo(topicInfoBo.getPageNo());
        topicInfoBoPageResult.setPageSize(topicInfoBo.getPageSize());
        List<TopicInfo> topicInfos=topicInfoService.queryByCategoryAndByLabelAndDifficult(topicInfoBo.getCategoryId(),topicInfoBo.getLabelId(),topicInfoBo.getSubjectDifficult());
        List<TopicInfoBo> topicInfoBos = TopicInfoConverter.INSTANCE.convertToTopicInfoBoList(topicInfos);
        topicInfoBoPageResult.setResult(topicInfoBos);
        topicInfoBoPageResult.setTotal(topicInfoBos.size());
        return topicInfoBoPageResult;
    }

    @Override
    public PageResult<TopicInfoBo> query(Long id) {
        PageResult<TopicInfoBo> topicInfoBoPageResult = new PageResult<>();
        TopicInfo topicInfo = topicInfoService.queryById(id);
        System.out.println(topicInfo);
        TopicTypeHandler handler = topicTypeHandlerFactory.getHandler(topicInfo.getSubjectType());
        TopicInfoBo query = handler.query(topicInfo);

        List<TopicMapping> topicMappings = topicMappingService.queryBySubjectId(query.getId());
        List<Long> labelName=new LinkedList<>();
        for (TopicMapping topicMapping : topicMappings) {
            labelName.add(topicMapping.getLabelId());
        }
        query.setLabelName(labelName);

        List<TopicInfoBo> topicInfoBoList = new LinkedList<>();
        topicInfoBoList.add(query);
        topicInfoBoPageResult.setResult(topicInfoBoList);
        return topicInfoBoPageResult;
    }

    @Override
    public PageResult<TopicInfoEs> getTopicPageBySearch(TopicInfoBo topicInfoBo) {
        TopicInfoEs topicInfoEs = new TopicInfoEs();
        topicInfoEs.setPageNo(topicInfoBo.getPageNo());
        topicInfoEs.setPageSize(topicInfoBo.getPageSize());
        topicInfoEs.setKeyWord(topicInfoBo.getKeyWord());
        return topicEsService.queryTopicList(topicInfoEs);
    }
}
