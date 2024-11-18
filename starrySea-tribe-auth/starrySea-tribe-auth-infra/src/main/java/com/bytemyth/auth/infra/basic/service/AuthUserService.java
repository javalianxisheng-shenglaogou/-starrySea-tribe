package com.bytemyth.auth.infra.basic.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.bytemyth.auth.infra.basic.entity.AuthUser;

import java.util.List;

/**
* @author LittleBear
* @description 针对表【auth_user(用户信息表)】的数据库操作Service
* @createDate 2024-11-18 16:58:43
*/
public interface AuthUserService extends IService<AuthUser> {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    AuthUser queryById(Long id);

    /**
     * 新增数据
     *
     * @param authUser 实例对象
     * @return 实例对象
     */
    Integer insert(AuthUser authUser);

    /**
     * 修改数据
     *
     * @param authUser 实例对象
     * @return 实例对象
     */
    Integer update(AuthUser authUser);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(Long id);

    /**
     * 根据条件查询数量
     */
    List<AuthUser> queryByCondition(AuthUser authUser);

    Integer updateByUserName(AuthUser authUser);

    List<AuthUser> listUserInfoByIds(List<String> ids);

}
