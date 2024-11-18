package com.bytemyth.auth.infra.basic.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bytemyth.auth.infra.basic.entity.AuthPermission;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author LittleBear
* @description 针对表【auth_permission】的数据库操作Service
* @createDate 2024-11-18 16:58:43
*/
public interface AuthPermissionService extends IService<AuthPermission> {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    AuthPermission queryById(Long id);


    /**
     * 新增数据
     *
     * @param authPermission 实例对象
     * @return 实例对象
     */
    int insert(AuthPermission authPermission);

    /**
     * 修改数据
     *
     * @param authPermission 实例对象
     * @return 实例对象
     */
    int update(AuthPermission authPermission);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(Long id);

    List<AuthPermission> queryByRoleList(List<Long> roleIdList);

}
