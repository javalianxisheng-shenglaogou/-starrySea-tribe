package com.bytemyth.topic.domain.enetity;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 题目分类
 * @TableName topic_category
 * @author: LittleBear
 */
@Data
public class TopicCategoryBO implements Serializable {
    /**
     * 主键
     */
    private Long id;

    /**
     * 分类名称
     */
    private String categoryName;

    /**
     * 分类的类型
     */
    private Integer categoryType;

    /**
     * 图标链接
     */
    private String imageUrl;

    /**
     * 父级id
     */
    private Long parentId;

    /**
     * 数量
     */
    private Integer count;

    /**
     * 标签bo数量
     */
    private List<TopicCategoryBO> labelBOList;
}