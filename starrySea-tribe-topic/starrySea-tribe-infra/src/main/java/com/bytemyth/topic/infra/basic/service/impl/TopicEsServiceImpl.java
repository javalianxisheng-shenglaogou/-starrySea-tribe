package com.bytemyth.topic.infra.basic.service.impl;


import com.bytemyth.topic.common.entity.PageResult;
import com.bytemyth.topic.common.enums.TopicInfoTypeEnum;
import com.bytemyth.topic.infra.basic.entity.EsTopicFields;
import com.bytemyth.topic.infra.basic.entity.TopicInfoEs;
import com.bytemyth.topic.infra.basic.es.EsIndexInfo;
import com.bytemyth.topic.infra.basic.es.EsRestClient;
import com.bytemyth.topic.infra.basic.es.EsSearchRequest;
import com.bytemyth.topic.infra.basic.es.EsSourceData;
import com.bytemyth.topic.infra.basic.service.TopicEsService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.MapUtils;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.common.text.Text;
import org.elasticsearch.index.query.BoolQueryBuilder;
import org.elasticsearch.index.query.MatchQueryBuilder;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.search.SearchHit;
import org.elasticsearch.search.SearchHits;
import org.elasticsearch.search.fetch.subphase.highlight.HighlightBuilder;
import org.elasticsearch.search.fetch.subphase.highlight.HighlightField;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

/**
*@Author:  OlderHard
*@CreateTime: 2024-11-19
*@Description: Es的Service层
*@Version: 1.0
*/

@Service
@Slf4j
public class TopicEsServiceImpl implements TopicEsService {

    @Override
    public boolean insert(TopicInfoEs topicInfoEs) {
        EsSourceData esSourceData = new EsSourceData();
         Map<String, Object> data=convertEsToSourceData(topicInfoEs);
         esSourceData.setData(data);
         esSourceData.setDocId(topicInfoEs.getDocId().toString());
         return EsRestClient.insertDoc(getEsIndexInfo(),esSourceData);
    }

    private Map<String, Object> convertEsToSourceData(TopicInfoEs topicInfoEs) {
        Map<String, Object> data = new HashMap<>();
        data.put(EsTopicFields.SUBJECT_ID, topicInfoEs.getSubjectId());
        data.put(EsTopicFields.DOC_ID, topicInfoEs.getDocId());
        data.put(EsTopicFields.SUBJECT_NAME, topicInfoEs.getSubjectName());
        data.put(EsTopicFields.SUBJECT_ANSWER, topicInfoEs.getSubjectAnswer());
        data.put(EsTopicFields.SUBJECT_TYPE, topicInfoEs.getSubjectType());
        data.put(EsTopicFields.CREATE_USER, topicInfoEs.getCreateUser());
        data.put(EsTopicFields.CREATE_TIME, topicInfoEs.getCreateTime());
        return data;
    }

    @Override
    public PageResult<TopicInfoEs> queryTopicList(TopicInfoEs topicInfoEs) {
        PageResult<TopicInfoEs> pageResult = new PageResult<>();
        EsSearchRequest esSearchRequest = createSearchListQuery(topicInfoEs);
        SearchResponse searchResponse = EsRestClient.searchWithTermQuery(getEsIndexInfo(), esSearchRequest);

        List<TopicInfoEs> topicInfoEsList = new LinkedList<>();
        SearchHits searchHits = searchResponse.getHits();
        if (searchHits == null || searchHits.getHits() == null) {
            pageResult.setPageNo(topicInfoEs.getPageNo());
            pageResult.setPageSize(topicInfoEs.getPageSize());
            pageResult.setRecords(topicInfoEsList);
            pageResult.setTotal(0);
            return pageResult;
        }
        SearchHit[] hits = searchHits.getHits();
        for (SearchHit hit : hits) {
            TopicInfoEs topicInfoEs1 = convertResult(hit);
            if (Objects.nonNull(topicInfoEs1)) {
                topicInfoEsList.add(topicInfoEs1);
            }
        }
        pageResult.setPageNo(topicInfoEs.getPageNo());
        pageResult.setPageSize(topicInfoEs.getPageSize());
        pageResult.setRecords(topicInfoEsList);
        pageResult.setTotal(Long.valueOf(searchHits.getTotalHits().value).intValue());
        return pageResult;
    }

    private TopicInfoEs convertResult(SearchHit hit) {
        Map<String, Object> sourceAsMap = hit.getSourceAsMap();
        if (CollectionUtils.isEmpty(sourceAsMap)) {
            return null;
        }
        TopicInfoEs result = new TopicInfoEs();
        result.setSubjectId(MapUtils.getLong(sourceAsMap, EsTopicFields.SUBJECT_ID));
        result.setSubjectName(MapUtils.getString(sourceAsMap, EsTopicFields.SUBJECT_NAME));

        result.setSubjectAnswer(MapUtils.getString(sourceAsMap, EsTopicFields.SUBJECT_ANSWER));

        result.setDocId(MapUtils.getLong(sourceAsMap, EsTopicFields.DOC_ID));
        result.setSubjectType(MapUtils.getInteger(sourceAsMap, EsTopicFields.SUBJECT_TYPE));
        result.setScore(new BigDecimal(String.valueOf(hit.getScore())).multiply(new BigDecimal("100.00")
                .setScale(2, RoundingMode.HALF_UP)));

        //处理name的高亮
        Map<String, HighlightField> highlightFields = hit.getHighlightFields();
        HighlightField subjectNameField = highlightFields.get(EsTopicFields.SUBJECT_NAME);
        if(Objects.nonNull(subjectNameField)){
            Text[] fragments = subjectNameField.getFragments();
            StringBuilder subjectNameBuilder = new StringBuilder();
            for (Text fragment : fragments) {
                subjectNameBuilder.append(fragment);
            }
            result.setSubjectName(subjectNameBuilder.toString());
        }

        //处理答案高亮
        HighlightField subjectAnswerField = highlightFields.get(EsTopicFields.SUBJECT_ANSWER);
        if(Objects.nonNull(subjectAnswerField)){
            Text[] fragments = subjectAnswerField.getFragments();
            StringBuilder subjectAnswerBuilder = new StringBuilder();
            for (Text fragment : fragments) {
                subjectAnswerBuilder.append(fragment);
            }
            result.setSubjectAnswer(subjectAnswerBuilder.toString());
        }

        return result;
    }

    private EsSearchRequest createSearchListQuery(TopicInfoEs req) {
        EsSearchRequest esSearchRequest = new EsSearchRequest();
        BoolQueryBuilder bq = new BoolQueryBuilder();
        MatchQueryBuilder subjectNameQueryBuilder =
                QueryBuilders.matchQuery(EsTopicFields.SUBJECT_NAME, req.getKeyWord());

        bq.should(subjectNameQueryBuilder);
        subjectNameQueryBuilder.boost(2);

        MatchQueryBuilder subjectAnswerQueryBuilder =
                QueryBuilders.matchQuery(EsTopicFields.SUBJECT_ANSWER, req.getKeyWord());
        bq.should(subjectAnswerQueryBuilder);

        MatchQueryBuilder subjectTypeQueryBuilder =
                QueryBuilders.matchQuery(EsTopicFields.SUBJECT_TYPE, TopicInfoTypeEnum.BRIEF.getCode());
        bq.must(subjectTypeQueryBuilder);
        bq.minimumShouldMatch(1);

        HighlightBuilder highlightBuilder = new HighlightBuilder().field("*").requireFieldMatch(false);
        highlightBuilder.preTags("<span style = \"color:red\">");
        highlightBuilder.postTags("</span>");

        esSearchRequest.setBq(bq);
        esSearchRequest.setHighlightBuilder(highlightBuilder);
        esSearchRequest.setFields(EsTopicFields.FIELD_QUERY);
        esSearchRequest.setFrom((req.getPageNo() - 1) * req.getPageSize());
        esSearchRequest.setSize(req.getPageSize());
        esSearchRequest.setNeedScroll(false);
        return esSearchRequest;
    }


    private EsIndexInfo getEsIndexInfo() {
        EsIndexInfo esIndexInfo = new EsIndexInfo();
        esIndexInfo.setClusterName("4f33050782ea");
        esIndexInfo.setIndexName("topic_index");
        return esIndexInfo;
    }
}
