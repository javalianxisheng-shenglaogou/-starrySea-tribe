package com.bytemyth.topic.infra.basic.mapper;

import com.bytemyth.topic.infra.basic.entity.TopicRedio;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 单选题信息表(TopicRedio)表数据库访问层
 *
 * @author makejava
 * @since 2024-11-15 20:05:13
 */
public interface TopicRedioDao {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    TopicRedio queryById(Long id);

    /**
     * 统计总行数
     *
     * @param topicRedio 查询条件
     * @return 总行数
     */
    long count(TopicRedio topicRedio);

    /**
     * 新增数据
     *
     * @param topicRedio 实例对象
     * @return 影响行数
     */
    int insert(TopicRedio topicRedio);

    /**
     * 批量新增数据（MyBatis原生foreach方法）
     *
     * @param entities List<TopicRedio> 实例对象列表
     * @return 影响行数
     */
    int insertBatch(@Param("entities") List<TopicRedio> entities);

    /**
     * 批量新增或按主键更新数据（MyBatis原生foreach方法）
     *
     * @param entities List<TopicRedio> 实例对象列表
     * @return 影响行数
     * @throws org.springframework.jdbc.BadSqlGrammarException 入参是空List的时候会抛SQL语句错误的异常，请自行校验入参
     */
    int insertOrUpdateBatch(@Param("entities") List<TopicRedio> entities);

    /**
     * 修改数据
     *
     * @param topicRedio 实例对象
     * @return 影响行数
     */
    int update(TopicRedio topicRedio);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    int deleteById(Long id);

}

