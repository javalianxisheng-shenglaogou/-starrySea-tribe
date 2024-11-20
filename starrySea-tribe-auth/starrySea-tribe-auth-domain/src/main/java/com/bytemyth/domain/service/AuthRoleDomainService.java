package com.bytemyth.domain.service;

import com.bytemyth.domain.entity.AuthRoleBO;
/*
 * 角色领域service
 *
 * @Param
 * @Return null
 * @Author LittleBear
 * @Date 2024/11/20 22:54
 **/
public interface AuthRoleDomainService {

    Boolean add(AuthRoleBO authRoleBO);

    Boolean update(AuthRoleBO authRoleBO);

    Boolean delete(AuthRoleBO authRoleBO);

}
