package com.bytemyth.topic.common.entity;


import lombok.Data;

/**
 * @Author: OlderHard
 * @CreateTime: 2024-11-16
 * @Description: 分页请求实体
 * @Version: 1.0
 */
@Data
public class PageInfo {

    /**
     * @Description: 默认页码
     */
    private Integer pageNo = 1;

    /**
     * @Description: 默认每页大小
     */
    private Integer pageSize = 20;

    public Integer getPageNo() {
        if (pageNo == null || pageNo < 1) {
            pageNo = 1;
        }
        return pageNo;
    }

    public Integer getPageSize() {
        if (pageSize == null || pageSize < 1 || pageSize > Integer.MAX_VALUE) {
            pageSize = 20;
        }
        return pageSize;
    }
}
