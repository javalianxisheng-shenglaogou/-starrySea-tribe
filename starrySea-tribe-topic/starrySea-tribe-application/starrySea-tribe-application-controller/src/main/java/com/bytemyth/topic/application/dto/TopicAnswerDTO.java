package com.bytemyth.topic.application.dto;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 题目信息表(TopicInfoDTO)实体类
 *
 * @author makejava
 * @since 2024-11-15 20:01:26
 */
@Data
public class TopicAnswerDTO implements Serializable {

    /**
     * @Description: 题目序号
     */
    private Long optionType;

    /**
     * @Description: 题目描述
     */
    private String optionContent;

    /**
     * @Description: 题目是否正确
     */
    private Integer isCorrect;

}

