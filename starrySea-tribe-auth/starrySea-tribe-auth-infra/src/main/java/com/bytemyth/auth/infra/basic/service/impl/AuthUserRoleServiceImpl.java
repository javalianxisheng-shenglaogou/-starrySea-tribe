package com.bytemyth.auth.infra.basic.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bytemyth.auth.infra.basic.entity.AuthUserRole;
import com.bytemyth.auth.infra.basic.mapper.AuthUserRoleDao;
import com.bytemyth.auth.infra.basic.service.AuthUserRoleService;
import org.springframework.stereotype.Service;

/**
* @author LittleBear
* @description 针对表【auth_user_role(用户角色表)】的数据库操作Service实现
* @createDate 2024-11-18 16:58:43
*/
@Service
public class AuthUserRoleServiceImpl extends ServiceImpl<AuthUserRoleDao, AuthUserRole>
implements AuthUserRoleService {

}
