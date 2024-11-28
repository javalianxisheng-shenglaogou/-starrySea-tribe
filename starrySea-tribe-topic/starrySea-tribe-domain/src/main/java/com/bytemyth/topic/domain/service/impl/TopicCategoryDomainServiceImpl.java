package com.bytemyth.topic.domain.service.impl;


import com.bytemyth.topic.common.enums.IsDeletedStateEnum;
import com.bytemyth.topic.domain.convert.TopicCategoryConverter;
import com.bytemyth.topic.domain.entity.TopicCategoryBo;
import com.bytemyth.topic.domain.entity.TopicLabelBo;
import com.bytemyth.topic.domain.service.TopicCategoryDomainService;
import com.bytemyth.topic.domain.util.CacheUtil;
import com.bytemyth.topic.infra.basic.entity.TopicCategory;
import com.bytemyth.topic.infra.basic.entity.TopicLabel;
import com.bytemyth.topic.infra.basic.entity.TopicMapping;
import com.bytemyth.topic.infra.basic.service.TopicCategoryService;
import com.bytemyth.topic.infra.basic.service.TopicLabelService;
import com.bytemyth.topic.infra.basic.service.TopicMappingService;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.MapUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import javax.annotation.Resource;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.stream.Collectors;

/**
 * @Author: OlderHard
 * @CreateTime: 2024-11-06
 * @Description:
 * @Version: 1.0
 */
@Service
@Slf4j
public class TopicCategoryDomainServiceImpl implements TopicCategoryDomainService {

    @Resource
    private TopicCategoryService topicCategoryService;

    @Autowired
    private CacheUtil cacheUtil;

    @Autowired
    private TopicMappingService topicMappingService;

    @Autowired
    private TopicLabelService topicLabelService;

    @Autowired
    private ThreadPoolExecutor labelThreadPool;
    @Override
    public void add(TopicCategoryBo topicCategoryBo) {
        TopicCategory topicCategory = TopicCategoryConverter.INSTANCE.convertBoToCategory(topicCategoryBo);
        topicCategoryService.insert(topicCategory);
    }

    @Override
    public TopicCategoryBo queryByCategoryName(TopicCategoryBo topicCategoryBo) {
        TopicCategory topicCategory = TopicCategoryConverter.INSTANCE.convertBoToCategory(topicCategoryBo);
        TopicCategory topicCategory1=topicCategoryService.queryByCategoryName(topicCategory);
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

    @SneakyThrows
    @Override
    public List<TopicCategoryBo> queryCategoryAndLabel(TopicCategoryBo topicCategoryBo) {
        Long id = topicCategoryBo.getId();
        String cacheKey="categoryAndLabel."+id;
        List<TopicCategoryBo> topicCategoryBos=cacheUtil.getResult(cacheKey,
                TopicCategoryBo.class,(key)->getTopicCategoryBOS(id));
        return topicCategoryBos;
    }

    private List<TopicCategoryBo> getTopicCategoryBOS(Long categoryId) {
        TopicCategory topicCategory = new TopicCategory();
        topicCategory.setId(categoryId);
        topicCategory.setIsDeleted(IsDeletedStateEnum.UN_DELETED.getCode());
        List<TopicCategory> query = topicCategoryService.query(topicCategory);
        List<TopicCategoryBo> topicCategoryBoList = TopicCategoryConverter.INSTANCE.convertCategoryListToBoList(query);
        Map<Long,List<TopicLabelBo>> map=new HashMap<>();
        List<CompletableFuture<Map<Long,List<TopicLabelBo>>>> completableFutureList=topicCategoryBoList.stream().map(category->
                CompletableFuture.supplyAsync(()->getTopicLabelBOList(category),labelThreadPool)
        ).collect(Collectors.toList());
        completableFutureList.forEach(future->{
            try{
                Map<Long, List<TopicLabelBo>> resultMap = future.get();
                if (!MapUtils.isEmpty(resultMap)) {
                    map.putAll(resultMap);
                }
            }catch (Exception e){
                e.printStackTrace();
            }
        });
        topicCategoryBoList.forEach(topicCategoryBo->{
            if (!CollectionUtils.isEmpty(map.get(topicCategoryBo.getId()))) {
                topicCategoryBo.setLabelBoList(map.get(topicCategoryBo.getId()));
            }
        });
        return topicCategoryBoList;
    }


    private Map<Long,List<TopicLabelBo>> getTopicLabelBOList(TopicCategoryBo topicCategoryBo) {
        Map<Long,List<TopicLabelBo>> labelMap=new HashMap<>();
        TopicMapping topicMapping = new TopicMapping();
        topicMapping.setCategoryId(topicCategoryBo.getId());
        List<TopicMapping> topicMappings = topicMappingService.queryBySubjectId(topicCategoryBo.getId());
        if (CollectionUtils.isEmpty(topicMappings)){
            return null;
        }
        List<Long> labelIdList = new LinkedList<>();
        for (TopicMapping topicMapping1 : topicMappings) {
            labelIdList.add(topicMapping1.getLabelId());
        }

        List<TopicLabel>topicLabelList=topicLabelService.queryByIdBatch(labelIdList);
        List<TopicLabelBo> topicLabelBoList=new LinkedList<>();
        for (TopicLabel topicLabel : topicLabelList) {
            TopicLabelBo topicLabelBo=new TopicLabelBo();
            topicLabelBo.setId(topicLabel.getId());
            topicLabelBo.setLabelName(topicLabel.getLabelName());
            topicLabelBo.setCategoryId(topicLabel.getCategoryId());
            topicLabelBo.setSortNum(topicLabel.getSortNum());
            topicLabelBoList.add(topicLabelBo);
        }
        labelMap.put(topicCategoryBo.getId(), topicLabelBoList);
        return labelMap;
    }
}
