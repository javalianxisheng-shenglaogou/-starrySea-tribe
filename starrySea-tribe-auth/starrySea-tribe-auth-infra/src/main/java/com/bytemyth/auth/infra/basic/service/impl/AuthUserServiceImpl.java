package com.bytemyth.auth.infra.basic.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bytemyth.auth.infra.basic.entity.AuthUser;
import com.bytemyth.auth.infra.basic.mapper.AuthUserDao;
import com.bytemyth.auth.infra.basic.service.AuthUserService;
import org.springframework.stereotype.Service;

/**
* @author LittleBear
* @description 针对表【auth_user(用户信息表)】的数据库操作Service实现
* @createDate 2024-11-18 16:58:43
*/
@Service
public class AuthUserServiceImpl extends ServiceImpl<AuthUserDao, AuthUser>
implements AuthUserService {

}
