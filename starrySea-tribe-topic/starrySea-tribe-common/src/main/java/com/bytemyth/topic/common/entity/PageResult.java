package com.bytemyth.topic.common.entity;


import lombok.Data;

import java.util.Collections;
import java.util.List;

/**
 * @Author: OlderHard
 * @CreateTime: 2024-11-16
 * @Description: 分页返回实体
 * @Version: 1.0
 */
@Data
public class PageResult<T> {

    private Integer pageNo = 1;

    private Integer pageSize = 20;

    private Integer total = 0;

    private Integer totalPages = 0;

    private List<T> result = Collections.emptyList();

    private Integer start = 1;

    private Integer end = 0;

    public void setRecords(List<T> result) {
        this.result = result;
        if (result != null && result.size() > 0) {
            setTotal(result.size());
        }
    }

    public void setResult(List<T> result) {
        this.result = result;
        if (result != null && result.size() > 0) {
            setTotal(result.size());
        }
    }

    public void setTotal(Integer total) {
        this.total = total;
        if (this.pageSize > 0) {
            this.totalPages = total % pageSize == 0 ? total / pageSize : total / pageSize + 1;
        }
        this.start = (this.pageSize > 0 ? (this.pageNo - 1) * pageSize : 0) + 1;
        this.end = (this.start - 1 + this.pageSize * (this.pageNo > 0 ? 1 : 0));
    }

    public void setPageSize(Integer pageSize) {
        if (pageSize != null && pageSize > 0) {
            this.pageSize = pageSize;
        }
    }

    public void setPageNo(Integer pageNo) {
        if (pageNo != null && pageNo > 0) {
            this.pageNo = pageNo;
        }
    }
}
