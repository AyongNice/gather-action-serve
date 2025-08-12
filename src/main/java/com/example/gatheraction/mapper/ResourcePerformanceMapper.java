package com.example.gatheraction.mapper;

import com.example.gatheraction.entity.ResourcePerformance;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 资源加载性能Mapper接口
 */
@Mapper
public interface ResourcePerformanceMapper {

    /**
     * 根据ID查询
     */
    ResourcePerformance selectById(Long id);

    /**
     * 根据ID删除
     */
    int deleteById(Long id);

    /**
     * 更新
     */
    int updateById(ResourcePerformance performance);

    /**
     * 根据页面事件ID查询
     */
    List<ResourcePerformance> selectByPageEventId(@Param("pageEventId") Long pageEventId);

    /**
     * 根据项目名称查询
     */
    List<ResourcePerformance> selectByProject(@Param("projectName") String projectName,
                                             @Param("resourceType") String resourceType,
                                             @Param("limit") Integer limit);

    /**
     * 根据资源类型查询
     */
    List<ResourcePerformance> selectByResourceType(@Param("resourceType") String resourceType,
                                                  @Param("projectName") String projectName,
                                                  @Param("limit") Integer limit);

    /**
     * 自定义插入方法
     */
    int insert(ResourcePerformance performance);

    /**
     * 批量插入
     */
    int batchInsert(@Param("list") List<ResourcePerformance> performances);

    /**
     * 平均加载时间按资源类型
     */
    List<Map<String, Object>> avgDurationByType(@Param("projectName") String projectName,
                                               @Param("date") String date,
                                               @Param("resourceType") String resourceType);

    /**
     * 慢资源查询
     */
    List<ResourcePerformance> selectSlowResources(@Param("projectName") String projectName,
                                                 @Param("threshold") Double threshold,
                                                 @Param("resourceType") String resourceType,
                                                 @Param("limit") Integer limit);

    /**
     * 资源加载趋势
     */
    List<Map<String, Object>> getResourceTrend(@Param("projectName") String projectName,
                                              @Param("startDate") LocalDateTime startDate,
                                              @Param("endDate") LocalDateTime endDate,
                                              @Param("resourceType") String resourceType);

    /**
     * 热门资源统计
     */
    List<Map<String, Object>> getPopularResources(@Param("projectName") String projectName,
                                                  @Param("date") String date,
                                                  @Param("limit") Integer limit);

    /**
     * 删除过期数据
     */
    int deleteExpiredData(@Param("expireDate") LocalDateTime expireDate,
                         @Param("projectName") String projectName);

    /**
     * 统计总数
     */
    Long countByProject(@Param("projectName") String projectName,
                       @Param("startDate") LocalDateTime startDate,
                       @Param("endDate") LocalDateTime endDate);
}
