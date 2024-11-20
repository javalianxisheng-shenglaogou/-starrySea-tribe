package com.bytemyth.topic.common.enums;

import lombok.Getter;

@Getter
public enum TopicInfoTypeEnum {
    REDIO(1,"单选"),
    MULTIPLE(2,"多选"),
    JUDGE(3,"判断"),
    BRIEF(4,"简答");

    public int code;

    public String desc;

    TopicInfoTypeEnum(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static TopicInfoTypeEnum getByCode(int codeVal){
        for(TopicInfoTypeEnum resultCodeEnum : TopicInfoTypeEnum.values()){
            if(resultCodeEnum.code == codeVal){
                return resultCodeEnum;
            }
        }
        return null;
    }
}
