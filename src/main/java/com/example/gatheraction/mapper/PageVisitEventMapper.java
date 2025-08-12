package com.example.gatheraction.mapper;

import com.example.gatheraction.entity.PageVisitEvent;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 页面访问事件Mapper接口
 */
@Mapper
public interface PageVisitEventMapper {

    /**
     * 根据ID查询
     */
    PageVisitEvent selectById(Long id);

    /**
     * 根据ID删除
     */
    int deleteById(Long id);

    /**
     * 更新
     */
    int updateById(PageVisitEvent event);

    /**
     * 根据项目名称和用户编码查询
     */
    List<PageVisitEvent> selectByProjectAndUser(@Param("projectName") String projectName,
                                               @Param("userCode") String userCode,
                                               @Param("limit") Integer limit);

    /**
     * 根据页面URL查询
     */
    List<PageVisitEvent> selectByPageUrl(@Param("pageUrl") String pageUrl,
                                        @Param("projectName") String projectName,
                                        @Param("limit") Integer limit);

    /**
     * 根据时间范围查询
     */
    List<PageVisitEvent> selectByTimeRange(@Param("startTime") Long startTime,
                                          @Param("endTime") Long endTime,
                                          @Param("projectName") String projectName);

    /**
     * 自定义插入方法
     */
    int insert(PageVisitEvent event);

    /**
     * 批量插入
     */
    int batchInsert(@Param("list") List<PageVisitEvent> events);

    /**
     * 统计页面访问次数
     */
    Integer countPageViews(@Param("projectName") String projectName,
                          @Param("date") String date,
                          @Param("actionType") String actionType);

    /**
     * 平均停留时间
     */
    Double avgRemainTime(@Param("projectName") String projectName,
                        @Param("date") String date);

    /**
     * 平均加载时间
     */
    Double avgLoadTime(@Param("projectName") String projectName,
                      @Param("date") String date);

    /**
     * 热门页面统计
     */
    List<Map<String, Object>> getPopularPages(@Param("projectName") String projectName,
                                             @Param("date") String date,
                                             @Param("limit") Integer limit);
}
