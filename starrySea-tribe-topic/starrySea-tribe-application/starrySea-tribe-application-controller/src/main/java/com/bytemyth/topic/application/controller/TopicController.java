package com.bytemyth.topic.application.controller;


import com.bytemyth.topic.application.convert.TopicAnswerDTOConverter;
import com.bytemyth.topic.application.convert.TopicCategoryDTOConverter;
import com.bytemyth.topic.application.convert.TopicInfoDTOConverter;
import com.bytemyth.topic.application.dto.TopicAnswerDTO;
import com.bytemyth.topic.application.dto.TopicInfoDTO;
import com.bytemyth.topic.application.dto.TopicInfoDetailDTO;
import com.bytemyth.topic.application.dto.TopicInfoPageDTO;
import com.bytemyth.topic.common.entity.PageResult;
import com.bytemyth.topic.common.entity.Result;
import com.bytemyth.topic.domain.convert.TopicAnswerConverter;
import com.bytemyth.topic.domain.convert.TopicInfoConverter;
import com.bytemyth.topic.domain.entity.TopicAnswerBo;
import com.bytemyth.topic.domain.entity.TopicCategoryBo;
import com.bytemyth.topic.domain.entity.TopicInfoBo;
import com.bytemyth.topic.domain.service.TopicInfoDomainService;
import com.bytemyth.topic.infra.basic.entity.TopicInfo;
import com.bytemyth.topic.infra.basic.entity.TopicInfoEs;
import com.google.common.base.Preconditions;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @Author: OlderHard
 * @CreateTime: 2024-11-15
 * @Description: 题目信息
 * @Version: 1.0
 */

@RestController
@RequestMapping("/subject")
@Slf4j
public class TopicController {

    @Autowired
    private TopicInfoDomainService topicInfoDomainService;

    /**
     * @Description: 新增题目
     * @param: topicInfoDTO
     * @return: Result
     */
    @PostMapping("/add")
    public Result add(@RequestBody TopicInfoDTO topicInfoDTO) {
        try {

            Preconditions.checkNotNull(topicInfoDTO.getCategoryIds(),"分类ids不能为空");
            Preconditions.checkArgument(!StringUtils.isBlank(topicInfoDTO.getSubjectName()),"题目名称不能为空");
            Preconditions.checkNotNull(topicInfoDTO.getSubjectDifficult(),"题目难度等级不能为空");
            Preconditions.checkNotNull(topicInfoDTO.getSubjectType(),"题目类型不能为空");
            Preconditions.checkNotNull(topicInfoDTO.getSubjectScore(),"题目分数不能为空");

            TopicInfoBo topicInfoBo = TopicInfoDTOConverter.INSTANCE.covertDTOToBo(topicInfoDTO);
            List<TopicAnswerBo> topicAnswerBoList = TopicAnswerDTOConverter.INSTANCE.covertDTOListToBoList(topicInfoDTO.getOptionList());
            topicInfoBo.setOptionList(topicAnswerBoList);
            topicInfoDomainService.add(topicInfoBo);

            return Result.ok();
        } catch (Exception e) {
            log.error("TopicController.add.error:{}",e.getMessage(),e);
            return Result.fail("新增题目失败");
        }
    }

    /**
     * @Description: 查询题目列表
     * @param: topicInfoDTO
     * @return: Result
     */
    @PostMapping("/getSubjectPage")
    public Result<PageResult<TopicInfoDTO>> getTopicPage(@RequestBody TopicInfoDTO topicInfoDTO) {
        try {
            Preconditions.checkNotNull(topicInfoDTO.getPageNo(),"分页页码不能为空");
            Preconditions.checkNotNull(topicInfoDTO.getPageSize(),"分页大小不能为空");
            Preconditions.checkNotNull(topicInfoDTO.getCategoryId(),"分类id不能为空");
            Preconditions.checkNotNull(topicInfoDTO.getLabelId(),"标签id不能为空");
            Preconditions.checkNotNull(topicInfoDTO.getSubjectDifficult(),"题目难度等级不能为空");

            TopicInfoBo topicInfoBo = TopicInfoDTOConverter.INSTANCE.covertDTOToBo(topicInfoDTO);
            PageResult<TopicInfoBo> boPageResult=topicInfoDomainService.getTopicPage(topicInfoBo);
            PageResult<TopicInfoPageDTO> topicInfoPageDTOPageResult = TopicInfoDTOConverter.INSTANCE.covertBoListToDTOPage(boPageResult);
            return Result.ok(topicInfoPageDTOPageResult);
        } catch (Exception e) {
            log.error("TopicController.getTopicPage.error:{}",e.getMessage(),e);
            return Result.fail("查询题目列表失败");
        }
    }

    /**
     * @Description: 查询题目详情
     * @param: topicInfoDTO
     * @return: Result
     */

    @PostMapping("/querySubjectInfo")
    public Result queryTopicInfo(@RequestBody TopicInfoDTO topicInfoDTO){
        try {
            Preconditions.checkNotNull(topicInfoDTO.getId(),"题目id不能为空");
            PageResult<TopicInfoBo> boPageResult=topicInfoDomainService.query(topicInfoDTO.getId());
            System.out.println(boPageResult);
            PageResult<TopicInfoDetailDTO> topicInfoDetailDTOPageResult = TopicInfoDTOConverter.INSTANCE.covertBoListToDetailDTO(boPageResult);

            System.out.println(topicInfoDetailDTOPageResult);
            return Result.ok(topicInfoDetailDTOPageResult);
        } catch (Exception e) {
            log.error("TopicController.queryTopicInfo.error:{}",e.getMessage(),e);
            return Result.fail("查询题目详情失败");
        }
    }


    /**
     * @Description: 全文检索
     * @param: TopicInfoDTO
     * @return: Result<PageResult<TopicInfoEs>>
     */

    @PostMapping("/getTopicPageBySearch")
    public Result<PageResult<TopicInfoEs>> getTopicPageBySearch(@RequestBody TopicInfoDTO topicInfoDTO){
        try {
            Preconditions.checkArgument(!StringUtils.isBlank(topicInfoDTO.getKeyWord()),"关键词不能为空");
            TopicInfoBo topicInfoBo = TopicInfoDTOConverter.INSTANCE.covertDTOToBo(topicInfoDTO);
            topicInfoBo.setPageNo(topicInfoDTO.getPageNo());
            topicInfoBo.setPageSize(topicInfoDTO.getPageSize());
            PageResult<TopicInfoEs> pageResult=topicInfoDomainService.getTopicPageBySearch(topicInfoBo);
            return Result.ok(pageResult);
        } catch (Exception e) {
            log.error("TopicController.getTopicPageBySearch.error:{}",e.getMessage(),e);
            return Result.fail("全文检索失败");
        }
    }
}
