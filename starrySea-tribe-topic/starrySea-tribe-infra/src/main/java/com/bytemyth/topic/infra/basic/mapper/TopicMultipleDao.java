package com.bytemyth.topic.infra.basic.mapper;

import com.bytemyth.topic.infra.basic.entity.TopicMultiple;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 多选题信息表(TopicMultiple)表数据库访问层
 *
 * @author makejava
 * @since 2024-11-15 20:05:50
 */
public interface TopicMultipleDao {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    TopicMultiple queryById(Long id);

    /**
     * 统计总行数
     *
     * @param topicMultiple 查询条件
     * @return 总行数
     */
    long count(TopicMultiple topicMultiple);

    /**
     * 新增数据
     *
     * @param topicMultiple 实例对象
     * @return 影响行数
     */
    int insert(TopicMultiple topicMultiple);

    /**
     * 批量新增数据（MyBatis原生foreach方法）
     *
     * @param entities List<TopicMultiple> 实例对象列表
     * @return 影响行数
     */
    int insertBatch(@Param("entities") List<TopicMultiple> entities);

    /**
     * 批量新增或按主键更新数据（MyBatis原生foreach方法）
     *
     * @param entities List<TopicMultiple> 实例对象列表
     * @return 影响行数
     * @throws org.springframework.jdbc.BadSqlGrammarException 入参是空List的时候会抛SQL语句错误的异常，请自行校验入参
     */
    int insertOrUpdateBatch(@Param("entities") List<TopicMultiple> entities);

    /**
     * 修改数据
     *
     * @param topicMultiple 实例对象
     * @return 影响行数
     */
    int update(TopicMultiple topicMultiple);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    int deleteById(Long id);

}

