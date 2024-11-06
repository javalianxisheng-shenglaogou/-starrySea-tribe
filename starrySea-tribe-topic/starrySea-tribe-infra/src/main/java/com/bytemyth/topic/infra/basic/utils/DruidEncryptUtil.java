package com.bytemyth.topic.infra.basic.utils;

import com.alibaba.druid.filter.config.ConfigTools;

import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;

/**
 * @Author: OlderHard
 * @CreateTime: 2024-11-06
 * @Description: 数据库加密工具
 * @Version: 1.0
 */

public class DruidEncryptUtil {
    private static String publicKey;

    private static String privateKey;

    static {
        try {
            String[] keyPair = ConfigTools.genKeyPair(512);
            publicKey = keyPair[0];
            System.out.println("privateKey:" + publicKey);
            privateKey = keyPair[1];
            System.out.println("publicKey:" + privateKey);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        } catch (NoSuchProviderException e) {
            e.printStackTrace();
        }
    }

    /**
     * @Description: 加密
     * @param: 原密码
     * @return: 加密密码
     */
    public static String encrypt(String plainText) throws Exception {
        String encrypt = ConfigTools.encrypt(publicKey, plainText);
        System.out.println("encrypt:" + encrypt);
        return encrypt;
    }

    /**
     * @Description: 解密
     * @param: 加密密码
     * @return: 原密码
     */
    public static String decrypt(String encryptText) throws Exception {
        String decrypt = ConfigTools.decrypt(privateKey, encryptText);
        System.out.println("decrypt:" + decrypt);
        return decrypt;
    }


    public static void main(String[] args) throws Exception {
        String encrypt = encrypt("1111111");
    }
}
