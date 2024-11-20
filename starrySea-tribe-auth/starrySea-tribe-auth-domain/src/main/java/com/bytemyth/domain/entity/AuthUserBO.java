package com.bytemyth.domain.entity;

import lombok.Data;

import java.io.Serializable;

/*
 * 角色bo
 *
 * @Param
 * @Return null
 * @Author LittleBear
 * @Date 2024/11/20 22:49
 **/
@Data
public class AuthUserBO implements Serializable {

    private Long id;

    private String userName;

    private String nickName;

    private String email;

    private String phone;

    private String password;

    private Integer sex;

    private String avatar;

    private Integer status;

    private String introduce;

    private String extJson;

}

