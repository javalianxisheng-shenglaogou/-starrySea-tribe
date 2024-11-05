package com.bytemyth.topic.common.entity;

import com.bytemyth.topic.common.enums.ResultCodeEnum;
import lombok.Data;

/**
 * @author : LittleBear
 * @description :
 * @createDate : 2024/11/5 20:55
 */
@Data
public class Result<T> {

    private boolean success;

    private int code;

    private String msg;

    private T data;

    public static Result ok(){
        Result result = new Result();
        result.setSuccess(true);
        result.setCode(ResultCodeEnum.SUCCESS.getCode());
        result.setMsg(ResultCodeEnum.SUCCESS.getDesc());
        return result;
    }

    public static Result ok(Object data){
        Result result = new Result();
        result.setSuccess(true);
        result.setCode(ResultCodeEnum.SUCCESS.getCode());
        result.setMsg(ResultCodeEnum.SUCCESS.getDesc());
        result.setData(data);
        return result;
    }
    public static Result fail(){
        Result result = new Result();
        result.setSuccess(true);
        result.setCode(ResultCodeEnum.FAIL.getCode());
        result.setMsg(ResultCodeEnum.FAIL.getDesc());
        return result;
    }

    public static Result fail(Object data){
        Result result = new Result();
        result.setSuccess(true);
        result.setCode(ResultCodeEnum.FAIL.getCode());
        result.setMsg(ResultCodeEnum.FAIL.getDesc());
        result.setData(data);
        return result;
    }

}
