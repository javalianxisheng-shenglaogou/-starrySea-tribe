package com.bytemyth.auth.infra.basic.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.bytemyth.auth.infra.basic.entity.AuthRolePermission;

import java.util.List;

/**
* @author LittleBear
* @description 针对表【auth_role_permission(角色权限关联表)】的数据库操作Service
* @createDate 2024-11-18 16:58:43
*/
public interface AuthRolePermissionService extends IService<AuthRolePermission> {
    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    AuthRolePermission queryById(Long id);

    /**
     * 新增数据
     *
     * @param authRolePermission 实例对象
     * @return 实例对象
     */
    AuthRolePermission insert(AuthRolePermission authRolePermission);

    int batchInsert(List<AuthRolePermission> authRolePermissionList);

    /**
     * 修改数据
     *
     * @param authRolePermission 实例对象
     * @return 实例对象
     */
    AuthRolePermission update(AuthRolePermission authRolePermission);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(Long id);

    List<AuthRolePermission> queryByCondition(AuthRolePermission authRolePermission);

}
