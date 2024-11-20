package com.bytemyth.topic.infra.basic.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.util.Date;
import java.io.Serializable;

/**
 * 简答题(TopicBrief)实体类
 *
 * @author makejava
 * @since 2024-11-15 20:06:47
 */
@Data
public class TopicBrief implements Serializable {
    private static final long serialVersionUID = -67359324406666789L;
/**
     * 主键
     */
    @TableId
    private Long id;
/**
     * 题目id
     */
    private Long subjectId;
/**
     * 题目答案
     */
    private String subjectAnswer;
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

