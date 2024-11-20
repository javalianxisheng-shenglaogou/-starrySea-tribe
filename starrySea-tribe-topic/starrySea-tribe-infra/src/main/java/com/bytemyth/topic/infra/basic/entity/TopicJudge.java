package com.bytemyth.topic.infra.basic.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.util.Date;
import java.io.Serializable;

/**
 * 判断题(TopicJudge)实体类
 *
 * @author makejava
 * @since 2024-11-15 20:06:23
 */
@Data
public class TopicJudge implements Serializable {
    private static final long serialVersionUID = 368268311993572728L;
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

