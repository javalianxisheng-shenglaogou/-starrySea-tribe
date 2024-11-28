package com.bytemyth.topic.infra.basic.es;


import lombok.Data;

import java.io.Serializable;

/**
 * @Author: OlderHard
 * @CreateTime: 2024-11-19
 * @Description: 索引类
 * @Version: 1.0
 */

@Data
public class EsIndexInfo implements Serializable {

    /**
    * 集群名称
    */
    private String clusterName;

    /**
     * 索引名称
     */
    private String indexName;
}
