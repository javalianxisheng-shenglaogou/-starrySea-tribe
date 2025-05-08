package com.bytemyth.topic.common.util;

import com.bytemyth.topic.common.context.LoginContextHolder;

import javax.security.auth.login.LoginContext;

/**
 * @author : LittleBear
 * @description :
 * @createDate : 2025/5/8 12:02
 */
public class LoginUtil {

    public static String getLoginId() {
        return LoginContextHolder.getLoginId();
    }
}
