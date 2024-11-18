package com.bytemyth.topic.infra.basic.es;


import lombok.Data;

/**
 * @Author: OlderHard
 * @CreateTime: 2024-11-19
 * @Description: Es的集群类
 * @Version: 1.0
 */

@Data
public class EsClusterConfig {


    /**
     * 集群名称
     */
    private String name;

    /**
     * 集群节点
     */
    private String nodes;
}
