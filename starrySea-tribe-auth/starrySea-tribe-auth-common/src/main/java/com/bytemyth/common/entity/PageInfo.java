package com.bytemyth.common.entity;

/*
 * 分页请求实体
 *
 * @Param
 * @Return null
 * @Author LittleBear
 * @Date 2024/11/20 22:28
 **/
public class PageInfo {

    /**
     * 当前页码（默认值为1）
     */
    private Integer pageNo = 1;

    /**
     * 每页显示条数（默认值为20）
     */
    private Integer pageSize = 20;

    /**
     * 获取当前页码（带有效性校验）
     * @return 有效页码（若pageNo无效则返回默认值1）
     */
    public Integer getPageNo() {
        if (pageNo == null || pageNo < 1) {
            return 1;
        }
        return pageNo;
    }
    /**
     * 获取每页显示条数（带有效性校验）
     * @return 有效页大小（若pageSize无效则返回默认值20）
     */

    public Integer getPageSize() {
        if (pageSize == null || pageSize < 1 || pageSize > Integer.MAX_VALUE) {
            return 20;
        }
        return pageSize;
    }


}
