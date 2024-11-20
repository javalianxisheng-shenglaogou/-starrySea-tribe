package com.bytemyth.topic.infra.basic.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.io.Serializable;

/**
 * 题目分类(TopicCategory)实体类
 *
 * @author makejava
 * @since 2024-11-06 10:28:02
 */
@Data
public class TopicCategory implements Serializable {
    private static final long serialVersionUID = 423979432416548830L;
/**
     * 主键
     */
    @TableId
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

