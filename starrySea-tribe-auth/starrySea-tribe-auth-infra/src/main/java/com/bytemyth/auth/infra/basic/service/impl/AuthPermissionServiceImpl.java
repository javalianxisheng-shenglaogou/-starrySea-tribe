package com.bytemyth.auth.infra.basic.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bytemyth.auth.infra.basic.entity.AuthPermission;
import com.bytemyth.auth.infra.basic.mapper.AuthPermissionDao;
import com.bytemyth.auth.infra.basic.service.AuthPermissionService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
* @author LittleBear
* @description 针对表【auth_permission】的数据库操作Service实现
* @createDate 2024-11-18 16:58:43
*/
@Service
public class AuthPermissionServiceImpl extends ServiceImpl<AuthPermissionDao, AuthPermission>
implements AuthPermissionService {

    @Resource
    private AuthPermissionDao authPermissionDao;

    @Override
    public AuthPermission queryById(Long id) {
        return this.authPermissionDao.queryById(id);
    }

    @Override
    public int insert(AuthPermission authPermission) {
        return this.authPermissionDao.insert(authPermission);

    }

    @Override
    public int update(AuthPermission authPermission) {
        return this.authPermissionDao.update(authPermission);
    }

    @Override
    public boolean deleteById(Long id) {
        return this.authPermissionDao.deleteById(id) > 0;
    }

    @Override
    public List<AuthPermission> queryByRoleList(List<Long> roleIdList) {
        return this.authPermissionDao.queryByRoleList(roleIdList);
    }
}
