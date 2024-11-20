package com.bytemyth.domain.service;


import com.bytemyth.domain.entity.AuthPermissionBO;

import java.util.List;

/*
 * 角色领域service
 *
 * @Param
 * @Return null
 * @Author LittleBear
 * @Date 2024/11/20 23:05
 **/
public interface AuthPermissionDomainService {

    Boolean add(AuthPermissionBO authPermissionBO);

    Boolean update(AuthPermissionBO authPermissionBO);

    Boolean delete(AuthPermissionBO authPermissionBO);

    List<String> getPermission(String userName);
}
