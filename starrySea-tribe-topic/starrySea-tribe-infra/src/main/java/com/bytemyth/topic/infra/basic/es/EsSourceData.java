package com.bytemyth.topic.infra.basic.es;


import lombok.Data;

import java.io.Serializable;
import java.util.Map;

/**
 * @Author: OlderHard
 * @CreateTime: 2024-11-19
 * @Description: 数据源
 * @Version: 1.0
 */

@Data
public class EsSourceData implements Serializable {

    private String docId;

    private Map<String, Object> data;
}
