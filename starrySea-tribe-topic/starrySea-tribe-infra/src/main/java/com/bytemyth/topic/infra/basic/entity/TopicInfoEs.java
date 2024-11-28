package com.bytemyth.topic.infra.basic.entity;


import com.bytemyth.topic.common.entity.PageInfo;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
*@Author:  OlderHard
*@CreateTime: 2024-11-19
*@Description: es请求类
*@Version: 1.0
*/
@Data
public class TopicInfoEs extends PageInfo implements Serializable {

    private Long subjectId;

    private Long docId;

    private String subjectName;

    private String subjectAnswer;

    private String createUser;

    private Long createTime;

    private Integer subjectType;

    private String keyWord;

    private BigDecimal score;
}
