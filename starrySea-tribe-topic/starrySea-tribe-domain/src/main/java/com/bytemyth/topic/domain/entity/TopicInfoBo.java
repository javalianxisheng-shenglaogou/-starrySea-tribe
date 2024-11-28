package com.bytemyth.topic.domain.entity;

import com.bytemyth.topic.common.entity.PageInfo;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 题目分类(TopicCategory)实体类
 *
 * @author makejava
 * @since 2024-11-06 10:28:02
 */
@Data
public class TopicInfoBo extends PageInfo implements Serializable {

    /**
     * @Description: 题目id
     */
    private Long id;
    /**
     * @Description: 题目名字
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
     * 题目答案
     */
    private String subjectAnswer;

    /**
     * @Description: 分类ids
     */
    private List<Long> categoryIds;

    /**
     * @Description: 标签ids
     */
    private List<Long> labelIds;

    /**
     * @Description: 答案信息详情
     */
    private List<TopicAnswerBo> optionList;

    private Long categoryId;

    private Long labelId;

    private List<Long> labelName;

    private String keyWord;

    /**
     * @Description: 创建人昵称
     */
    private String createUser;

    /**
     * @Description: 创建人头像
     */
    private String createUserAvatar;

    /**
     * @Description: 题目数量
     */
    private Integer topicCount;


}

