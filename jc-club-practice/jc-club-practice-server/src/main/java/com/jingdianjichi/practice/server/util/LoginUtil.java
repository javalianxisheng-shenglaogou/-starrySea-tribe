package com.jingdianjichi.practice.server.util;

import com.jingdianjichi.practice.server.config.context.LoginContextHolder;

/**
 * 用户登录util
 *
 * @author: LittleBear
 * @date: 2024/11/26
 */
public class LoginUtil {

    public static String getLoginId() {
        return LoginContextHolder.getLoginId();
    }


}
