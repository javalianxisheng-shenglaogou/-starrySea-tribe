package com.bytemyth.topic.infra.basic.mapper;

import com.bytemyth.topic.infra.basic.entity.TopicCategory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 题目分类(TopicCategory)表数据库访问层
 *
 * @author makejava
 * @since 2024-11-06 10:28:01
 */
@Mapper
public interface TopicCategoryDao {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    TopicCategory queryById(Long id);


    /**
     * 统计总行数
     *
     * @param topicCategory 查询条件
     * @return 总行数
     */
    long count(TopicCategory topicCategory);

    /**
     * 新增数据
     *
     * @param topicCategory 实例对象
     * @return null
     */
    void insert(TopicCategory topicCategory);

    /**
     * 批量新增数据（MyBatis原生foreach方法）
     *
     * @param entities List<TopicCategory> 实例对象列表
     * @return 影响行数
     */
    int insertBatch(@Param("entities") List<TopicCategory> entities);

    /**
     * 批量新增或按主键更新数据（MyBatis原生foreach方法）
     *
     * @param entities List<TopicCategory> 实例对象列表
     * @return 影响行数
     * @throws org.springframework.jdbc.BadSqlGrammarException 入参是空List的时候会抛SQL语句错误的异常，请自行校验入参
     */
    int insertOrUpdateBatch(@Param("entities") List<TopicCategory> entities);

    /**
     * 修改数据
     *
     * @param topicCategory 实例对象
     * @return 影响行数
     */
    void update(TopicCategory topicCategory);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    void deleteById(Long id);

    TopicCategory queryByCategoryName(TopicCategory topicCategory);

    List<TopicCategory> query(TopicCategory topicCategory);
}

