package com.bytemyth.auth.infra.basic.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.bytemyth.auth.infra.basic.entity.AuthUserRole;

/**
* @author LittleBear
* @description 针对表【auth_user_role(用户角色表)】的数据库操作Service
* @createDate 2024-11-18 16:58:43
*/
public interface AuthUserRoleService extends IService<AuthUserRole> {


    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    AuthUserRole queryById(Long id);

    /**
     * 新增数据
     *
     * @param authUserRole 实例对象
     * @return 实例对象
     */
    AuthUserRole insert(AuthUserRole authUserRole);

    /**
     * 修改数据
     *
     * @param authUserRole 实例对象
     * @return 实例对象
     */
    AuthUserRole update(AuthUserRole authUserRole);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(Long id);

}
