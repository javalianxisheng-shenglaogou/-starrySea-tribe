package com.bytemyth.topic.infra.basic.mapper;

import com.bytemyth.topic.infra.basic.entity.TopicInfo;
import com.bytemyth.topic.infra.basic.entity.TopicLabel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 题目信息表(TopicInfo)表数据库访问层
 *
 * @author makejava
 * @since 2024-11-15 20:01:25
 */
@Mapper
public interface TopicInfoDao {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    TopicInfo queryById(Long id);

    /**
     * 统计总行数
     *
     * @param topicInfo 查询条件
     * @return 总行数
     */
    long count(TopicInfo topicInfo);

    /**
     * 新增数据
     *
     * @param topicInfo 实例对象
     * @return 影响行数
     */
    Long insert(TopicInfo topicInfo);

    /**
     * 批量新增数据（MyBatis原生foreach方法）
     *
     * @param entities List<TopicInfo> 实例对象列表
     * @return 影响行数
     */
    int insertBatch(@Param("entities") List<TopicInfo> entities);

    /**
     * 批量新增或按主键更新数据（MyBatis原生foreach方法）
     *
     * @param entities List<TopicInfo> 实例对象列表
     * @return 影响行数
     * @throws org.springframework.jdbc.BadSqlGrammarException 入参是空List的时候会抛SQL语句错误的异常，请自行校验入参
     */
    int insertOrUpdateBatch(@Param("entities") List<TopicInfo> entities);

    /**
     * 修改数据
     *
     * @param topicInfo 实例对象
     * @return 影响行数
     */
    int update(TopicInfo topicInfo);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    int deleteById(Long id);



    List<TopicInfo> queryByCategoryAndByLabelAndDifficult(@Param("categoryId") Long categoryId,
                                                          @Param("labelId") Long labelId,
                                                          @Param("subjectDifficult") Integer subjectDifficult);

}

