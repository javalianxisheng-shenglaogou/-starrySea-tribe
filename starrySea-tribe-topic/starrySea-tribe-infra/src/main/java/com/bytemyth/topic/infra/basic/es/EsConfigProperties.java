package com.bytemyth.topic.infra.basic.es;


import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author: OlderHard
 * @CreateTime: 2024-11-19
 * @Description: 配置类
 * @Version: 1.0
 */
@Component
@ConfigurationProperties("es.cluster")
public class EsConfigProperties {

    private List<EsClusterConfig> esClusterConfigs = new ArrayList<>();

    public List<EsClusterConfig> getEsClusterConfigs() {
        return esClusterConfigs;
    }
    public void setEsClusterConfigs(List<EsClusterConfig> esClusterConfigs) {
        this.esClusterConfigs = esClusterConfigs;
    }
}
