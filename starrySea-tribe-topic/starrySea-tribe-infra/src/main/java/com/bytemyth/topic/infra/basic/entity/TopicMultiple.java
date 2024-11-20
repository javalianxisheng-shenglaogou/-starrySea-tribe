package com.bytemyth.topic.infra.basic.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.util.Date;
import java.io.Serializable;

/**
 * 多选题信息表(TopicMultiple)实体类
 *
 * @author makejava
 * @since 2024-11-15 20:05:50
 */
@Data
public class TopicMultiple implements Serializable {
    private static final long serialVersionUID = 483983668054049859L;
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
     * 选项类型
     */
    private Integer optionType;
/**
     * 选项内容
     */
    private String optionContent;
/**
     * 是否正确
     */
    private Integer isCorrect;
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

