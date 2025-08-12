package com.example.gatheraction.mapper;

import com.example.gatheraction.entity.UserInteractionEvent;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 用户交互事件Mapper接口
 */
@Mapper
public interface UserInteractionEventMapper {

    /**
     * 根据ID查询
     */
    UserInteractionEvent selectById(Long id);

    /**
     * 根据ID删除
     */
    int deleteById(Long id);

    /**
     * 更新
     */
    int updateById(UserInteractionEvent event);

    /**
     * 根据项目名称和用户编码查询
     */
    List<UserInteractionEvent> selectByProjectAndUser(@Param("projectName") String projectName,
                                                     @Param("userCode") String userCode,
                                                     @Param("limit") Integer limit);

    /**
     * 根据事件类型查询
     */
    List<UserInteractionEvent> selectByActionType(@Param("actionType") String actionType,
                                                 @Param("projectName") String projectName,
                                                 @Param("limit") Integer limit);

    /**
     * 根据时间范围查询
     */
    List<UserInteractionEvent> selectByTimeRange(@Param("startTime") Long startTime,
                                                @Param("endTime") Long endTime,
                                                @Param("projectName") String projectName);

    /**
     * 自定义插入方法
     */
    int insert(UserInteractionEvent event);

    /**
     * 批量插入
     */
    int batchInsert(@Param("list") List<UserInteractionEvent> events);

    /**
     * 统计查询
     */
    Integer countByProjectAndDate(@Param("projectName") String projectName,
                                 @Param("date") String date,
                                 @Param("actionType") String actionType);

    // 统计人数：按项目
    List<Map<String, Object>> countUsersByProject();

    // 统计人数：按项目内 business_data
    List<Map<String, Object>> countUsersByBusinessData(@Param("projectName") String projectName);

    // 统计人数：按项目内 system_type
    List<Map<String, Object>> countUsersBySystemType(@Param("projectName") String projectName);

    // 统计人数：按项目内 resolution
    List<Map<String, Object>> countUsersByResolution(@Param("projectName") String projectName);

    // 统计人数：按项目内 element_text
    List<Map<String, Object>> countUsersByElementText(@Param("projectName") String projectName);

    // 统计人数：按项目内 phone_brand
    List<Map<String, Object>> countUsersByPhoneBrand(@Param("projectName") String projectName);

    // 统计人数：按项目内 phone_version
    List<Map<String, Object>> countUsersByPhoneVersion(@Param("projectName") String projectName);

    // 统计人数：按项目内 24小时(按小时)
    List<Map<String, Object>> countUsersByHour(@Param("projectName") String projectName);
}
