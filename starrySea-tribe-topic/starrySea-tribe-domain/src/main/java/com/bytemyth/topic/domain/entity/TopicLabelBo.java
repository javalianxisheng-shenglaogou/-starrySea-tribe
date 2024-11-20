package com.bytemyth.topic.domain.entity;


import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 题目标签表(TopicLabel)实体类
 *
 * @author makejava
 * @since 2024-11-12 16:00:27
 */
@Data
public class TopicLabelBo implements Serializable {
/**
     * 主键
     */
    private Long id;
/**
     * 标签名称
     */
    private String labelName;
/**
     * 排序
     */
    private Integer sortNum;
/**
     * 分类id
     */
    private String categoryId;

}

