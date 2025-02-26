package com.bytemyth.topic.infra.basic.mapper;

import com.bytemyth.topic.infra.basic.entity.TopicCategory;
import com.bytemyth.topic.infra.basic.entity.TopicLabel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

/**
 * 题目标签表(TopicLabel)表数据库访问层
 *
 * @author makejava
 * @since 2024-11-12 16:00:26
 */
@Mapper
public interface TopicLabelDao {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    TopicLabel queryById(Long id);

    /**
     * 统计总行数
     *
     * @param topicLabel 查询条件
     * @return 总行数
     */
    long count(TopicLabel topicLabel);

    /**
     * 新增数据
     *
     * @param topicLabel 实例对象
     * @return 影响行数
     */
    int insert(TopicLabel topicLabel);

    /**
     * 批量新增数据（MyBatis原生foreach方法）
     *
     * @param entities List<TopicLabel> 实例对象列表
     * @return 影响行数
     */
    int insertBatch(@Param("entities") List<TopicLabel> entities);

    /**
     * 批量新增或按主键更新数据（MyBatis原生foreach方法）
     *
     * @param entities List<TopicLabel> 实例对象列表
     * @return 影响行数
     * @throws org.springframework.jdbc.BadSqlGrammarException 入参是空List的时候会抛SQL语句错误的异常，请自行校验入参
     */
    int insertOrUpdateBatch(@Param("entities") List<TopicLabel> entities);

    /**
     * 修改数据
     *
     * @param topicLabel 实例对象
     * @return 影响行数
     */
    int update(TopicLabel topicLabel);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    int deleteById(Long id);

    TopicLabel queryByLabelName(TopicLabel topicLabel);

    List<TopicLabel> queryByCategoryId(Long categoryId);

    List<TopicLabel> queryByIdBatch(List<Long> labelIdList);

}

