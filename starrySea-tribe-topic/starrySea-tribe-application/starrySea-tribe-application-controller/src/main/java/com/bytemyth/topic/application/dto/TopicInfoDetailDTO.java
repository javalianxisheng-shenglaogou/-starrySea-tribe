package com.bytemyth.topic.application.dto;


import com.bytemyth.topic.common.entity.PageInfo;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @Author: OlderHard
 * @CreateTime: 2024-11-16
 * @Description: 向前端返回数据：题目的详细信息
 * @Version: 1.0
 */

@Data
public class TopicInfoDetailDTO extends PageInfo implements Serializable {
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

    private List<Long> labelName;

}
