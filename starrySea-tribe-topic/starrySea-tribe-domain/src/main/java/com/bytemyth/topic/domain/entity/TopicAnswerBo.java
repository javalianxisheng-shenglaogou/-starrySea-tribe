package com.bytemyth.topic.domain.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * 题目分类(TopicCategory)实体类
 *
 * @author makejava
 * @since 2024-11-06 10:28:02
 */
@Data
public class TopicAnswerBo implements Serializable {

    /**
     * 主键
     */
    private Long id;

    /**
     * @Description: 题目序号
     */
    private Long optionType;

    /**
     * @Description: 题目内容
     */
    private String optionContent;

    /**
     * @Description: 题目是否正确
     */
    private Integer isCorrect;

}

