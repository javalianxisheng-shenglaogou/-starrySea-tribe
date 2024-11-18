package com.bytemyth.topic.infra.basic.mapper;

import com.bytemyth.topic.infra.basic.entity.TopicJudge;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 判断题(TopicJudge)表数据库访问层
 *
 * @author makejava
 * @since 2024-11-15 20:06:23
 */
@Mapper
public interface TopicJudgeDao {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    TopicJudge queryById(Long id);

    /**
     * 统计总行数
     *
     * @param topicJudge 查询条件
     * @return 总行数
     */
    long count(TopicJudge topicJudge);

    /**
     * 新增数据
     *
     * @param topicJudge 实例对象
     * @return 影响行数
     */
    int insert(TopicJudge topicJudge);

    /**
     * 批量新增数据（MyBatis原生foreach方法）
     *
     * @param entities List<TopicJudge> 实例对象列表
     * @return 影响行数
     */
    int insertBatch(@Param("entities") List<TopicJudge> entities);

    /**
     * 批量新增或按主键更新数据（MyBatis原生foreach方法）
     *
     * @param entities List<TopicJudge> 实例对象列表
     * @return 影响行数
     * @throws org.springframework.jdbc.BadSqlGrammarException 入参是空List的时候会抛SQL语句错误的异常，请自行校验入参
     */
    int insertOrUpdateBatch(@Param("entities") List<TopicJudge> entities);

    /**
     * 修改数据
     *
     * @param topicJudge 实例对象
     * @return 影响行数
     */
    int update(TopicJudge topicJudge);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    int deleteById(Long id);

}

