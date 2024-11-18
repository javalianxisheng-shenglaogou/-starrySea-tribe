package com.bytemyth.auth.infra.basic.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.bytemyth.auth.infra.basic.entity.AuthRole;

import java.util.List;

/**
* @author LittleBear
* @description 针对表【auth_role】的数据库操作Service
* @createDate 2024-11-18 16:58:43
*/
public interface AuthRoleService extends IService<AuthRole> {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    AuthRole queryById(Long id);

    /**
     * 新增数据
     *
     * @param authRole 实例对象
     * @return 实例对象
     */
    int insert(AuthRole authRole);

    /**
     * 修改数据
     *
     * @param authRole 实例对象
     * @return 实例对象
     */
    int update(AuthRole authRole);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(Long id);


    /**
     * 根据条件查询角色
     */
    AuthRole queryByCondition(AuthRole authRole);

    List<AuthRole> queryByRoleList(List<Long> roleIdList);

}
