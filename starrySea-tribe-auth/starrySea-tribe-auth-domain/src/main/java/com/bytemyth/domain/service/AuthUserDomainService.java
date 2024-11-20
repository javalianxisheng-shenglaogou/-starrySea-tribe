package com.bytemyth.domain.service;


import cn.dev33.satoken.stp.SaTokenInfo;
import com.bytemyth.domain.entity.AuthUserBO;

import java.util.List;

/*
 * 用户领域service
 *
 * @Param
 * @Return null
 * @Author LittleBear
 * @Date 2024/11/20 22:55
 **/
public interface AuthUserDomainService {

    /**
     * 注册
     */
    Boolean register(AuthUserBO authUserBO);

    /**
     * 更新用户信息
     */
    Boolean update(AuthUserBO authUserBO);

    /**
     * 更新用户信息
     */
    Boolean delete(AuthUserBO authUserBO);

    SaTokenInfo doLogin(String validCode);

    AuthUserBO getUserInfo(AuthUserBO authUserBO);

    List<AuthUserBO> listUserInfoByIds(List<String> ids);
}

