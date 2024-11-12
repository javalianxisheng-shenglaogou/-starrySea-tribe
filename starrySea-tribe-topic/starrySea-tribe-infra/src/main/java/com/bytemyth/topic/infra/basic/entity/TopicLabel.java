package com.bytemyth.topic.infra.basic.entity;


import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.util.Date;
import java.io.Serializable;

/**
 * 题目标签表(TopicLabel)实体类
 *
 * @author makejava
 * @since 2024-11-12 16:00:27
 */
@Data
public class TopicLabel implements Serializable {
    private static final long serialVersionUID = -50265198734790122L;
/**
     * 主键
     */
    @TableId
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
/**
     * 创建人
     */
    private String createdBy;
/**
     * 创建时间
     */
    private Date createdTime;
/**
     * 更新人
     */
    private String updatedBy;
/**
     * 更新时间
     */
    private Date updatedTime;
/**
     * 是否删除
     */
    private Integer isDeleted;

}

