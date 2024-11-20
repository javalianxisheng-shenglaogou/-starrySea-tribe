package com.bytemyth.topic.infra.basic.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.util.Date;
import java.io.Serializable;

/**
 * 题目信息表(TopicInfo)实体类
 *
 * @author makejava
 * @since 2024-11-15 20:01:26
 */
@Data
public class TopicInfo implements Serializable {
    private static final long serialVersionUID = -56178963561577122L;
/**
     * 主键
     */
    @TableId
    private Long id;
/**
     * 题目名称
     */
    private String subjectName;
/**
     * 题目难度
     */
    private Integer subjectDifficult;
/**
     * 出题人名
     */
    private String settleName;
/**
     * 题目类型 1单选 2多选 3判断 4简答
     */
    private Integer subjectType;
/**
     * 题目分数
     */
    private Integer subjectScore;
/**
     * 题目解析
     */
    private String subjectParse;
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

