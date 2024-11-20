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
public class AuthRoleBO implements Serializable {

    private Long id;
    
    private String roleName;
    
    private String roleKey;

}

