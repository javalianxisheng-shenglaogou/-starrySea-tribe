package com.bytemyth.topic.infra.basic.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.util.Date;
import java.io.Serializable;

/**
 * 单选题信息表(TopicRedio)实体类
 *
 * @author makejava
 * @since 2024-11-15 20:05:14
 */
@Data
public class TopicRedio implements Serializable {
    private static final long serialVersionUID = -95448277604172191L;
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
     * a,b,c,d,e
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

