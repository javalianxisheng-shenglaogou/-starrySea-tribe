package com.bytemyth.topic.common.enums;

import lombok.Getter;

/**
 * @author : LittleBear
 * @description :
 * @createDate : 2024/11/5 20:24
 */
@Getter
public enum IsDeletedStateEnum {
    DELETED(1,"已删除"),
    UN_DELETED(0,"未删除");

    public int code;

    public String desc;

    IsDeletedStateEnum(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static IsDeletedStateEnum getByCode(int codeVal){
        for(IsDeletedStateEnum resultCodeEnum : IsDeletedStateEnum.values()){
            if(resultCodeEnum.code == codeVal){
                return resultCodeEnum;
            }
        }
        return null;
    }
}
