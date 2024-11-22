package com.bytemyth.topic.infra.basic.mapper;

import com.bytemyth.topic.infra.basic.entity.TopicMapping;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 题目分类关系表(TopicMapping)表数据库访问层
 *
 * @author makejava
 * @since 2024-11-15 19:58:03
 */
public interface TopicMappingDao {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    TopicMapping queryById(Long id);
    /**
     * 统计总行数
     *
     * @param topicMapping 查询条件
     * @return 总行数
     */
    long count(TopicMapping topicMapping);

    /**
     * 新增数据
     *
     * @param topicMapping 实例对象
     * @return 影响行数
     */
    int insert(TopicMapping topicMapping);

    /**
     * 批量新增数据（MyBatis原生foreach方法）
     *
     * @param entities List<TopicMapping> 实例对象列表
     * @return 影响行数
     */
    int insertBatch(@Param("entities") List<TopicMapping> entities);

    /**
     * 批量新增或按主键更新数据（MyBatis原生foreach方法）
     *
     * @param entities List<TopicMapping> 实例对象列表
     * @return 影响行数
     * @throws org.springframework.jdbc.BadSqlGrammarException 入参是空List的时候会抛SQL语句错误的异常，请自行校验入参
     */
    int insertOrUpdateBatch(@Param("entities") List<TopicMapping> entities);

    /**
     * 修改数据
     *
     * @param topicMapping 实例对象
     * @return 影响行数
     */
    int update(TopicMapping topicMapping);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    int deleteById(Long id);

    List<TopicMapping> queryBySubjectId(Long subjectId);
}

