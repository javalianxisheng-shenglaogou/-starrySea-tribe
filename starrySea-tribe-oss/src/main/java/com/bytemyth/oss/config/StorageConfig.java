package com.bytemyth.oss.config;

import com.bytemyth.oss.adapter.AliStorageAdapter;
import com.bytemyth.oss.adapter.MinioStorageAdapter;
import com.bytemyth.oss.adapter.StorageAdapter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/*
 * 文件存储config
 *
 * @Param
 * @Return null
 * @Author LittleBear
 * @Date 2024/11/20 18:22
 **/
@Configuration
@RefreshScope
public class StorageConfig {

    @Value("${storage.service.type}")
    private String storageType;

    @Bean
    @RefreshScope
    public StorageAdapter storageService() {
        if ("minio".equals(storageType)) {
            return new MinioStorageAdapter();
        } else if ("aliyun".equals(storageType)) {
            return new AliStorageAdapter();
        } else {
            throw new IllegalArgumentException("未找到对应的文件存储处理器");
        }
    }

}
