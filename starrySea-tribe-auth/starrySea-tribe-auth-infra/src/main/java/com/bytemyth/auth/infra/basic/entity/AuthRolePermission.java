package com.bytemyth.auth.infra.basic.entity;


import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 角色权限关联表
 * @TableName auth_role_permission
 */
@Data
public class AuthRolePermission implements Serializable {
    /**
     * 
     */
    private Long id;

    /**
     * 角色id
     */
    private Long roleId;

    /**
     * 权限id
     */
    private Long permissionId;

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
    private String updateBy;

    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 
     */
    private Integer isDeleted;

    private static final long serialVersionUID = 1L;
}