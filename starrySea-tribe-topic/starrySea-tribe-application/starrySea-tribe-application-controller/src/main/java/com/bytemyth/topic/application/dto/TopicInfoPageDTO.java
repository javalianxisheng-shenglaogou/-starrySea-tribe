package com.bytemyth.topic.application.dto;


import com.bytemyth.topic.common.entity.PageInfo;
import lombok.Data;

import java.io.Serializable;

/**
 * @Author: OlderHard
 * @CreateTime: 2024-11-16
 * @Description: 向前端返回数据：查询题目列表
 * @Version: 1.0
 */

@Data
public class TopicInfoPageDTO extends PageInfo implements Serializable {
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

}
