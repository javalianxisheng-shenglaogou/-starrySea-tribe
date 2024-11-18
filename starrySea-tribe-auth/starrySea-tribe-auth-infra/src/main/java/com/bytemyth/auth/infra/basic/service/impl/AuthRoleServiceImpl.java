package com.bytemyth.auth.infra.basic.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bytemyth.auth.infra.basic.entity.AuthRole;
import com.bytemyth.auth.infra.basic.mapper.AuthRoleDao;
import com.bytemyth.auth.infra.basic.service.AuthRoleService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
* @author LittleBear
* @description 针对表【auth_role】的数据库操作Service实现
* @createDate 2024-11-18 16:58:43
*/
@Service
public class AuthRoleServiceImpl extends ServiceImpl<AuthRoleDao, AuthRole>
implements AuthRoleService {

    @Resource
    private AuthRoleDao authRoleDao;

    @Override
    public AuthRole queryById(Long id) {
        return this.authRoleDao.queryById(id);
    }

    @Override
    public int insert(AuthRole authRole) {
        return this.authRoleDao.insert(authRole);
    }

    @Override
    public int update(AuthRole authRole) {
        return this.authRoleDao.update(authRole);
    }

    @Override
    public boolean deleteById(Long id) {
        return this.authRoleDao.deleteById(id) > 0;
    }

    @Override
    public AuthRole queryByCondition(AuthRole authRole) {
        return authRoleDao.queryAllByLimit(authRole);
    }

    @Override
    public List<AuthRole> queryByRoleList(List<Long> roleIdList) {
        return authRoleDao.queryByRoleList(roleIdList);
    }
}
