package com.example.gatheraction.service.impl;

import com.example.gatheraction.dto.TrackingEventDTO;
import com.example.gatheraction.entity.PageVisitEvent;
import com.example.gatheraction.entity.ResourcePerformance;
import com.example.gatheraction.entity.UserInteractionEvent;
import com.example.gatheraction.mapper.PageVisitEventMapper;
import com.example.gatheraction.mapper.ResourcePerformanceMapper;
import com.example.gatheraction.mapper.UserInteractionEventMapper;
import com.example.gatheraction.service.TrackingEventService;
import com.example.gatheraction.util.SnowflakeIdGenerator;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * 埋点事件服务实现类
 */
@Service
public class TrackingEventServiceImpl implements TrackingEventService {

    @Autowired
    private UserInteractionEventMapper userInteractionEventMapper;

    @Autowired
    private PageVisitEventMapper pageVisitEventMapper;

    @Autowired
    private ResourcePerformanceMapper resourcePerformanceMapper;

    @Autowired
    private SnowflakeIdGenerator snowflakeIdGenerator;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    @Transactional
    public int batchSaveTrackingEvents(List<TrackingEventDTO> events) {
        int successCount = 0;
        for (TrackingEventDTO event : events) {
            if (saveTrackingEvent(event)) {
                successCount++;
            }
        }
        return successCount;
    }

    @Override
    @Transactional
    public boolean saveTrackingEvent(TrackingEventDTO event) {
        try {
            String actionType = event.getActionType();
            
            // 根据actionType判断事件类型并保存到对应的表
            switch (actionType) {
                case "pageLoad":
                case "pagejump":
                    return savePageVisitEvent(event);
                case "click":
                case "click-img":
                    return saveUserInteractionEvent(event);
                default:
                    // 未知类型，记录日志但不抛异常
                    System.err.println("未知的事件类型: " + actionType);
                    return false;
            }
        } catch (Exception e) {
            System.err.println("保存埋点事件失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 保存页面访问事件
     */
    private boolean savePageVisitEvent(TrackingEventDTO dto) throws JsonProcessingException {
        PageVisitEvent event = new PageVisitEvent();

        // 使用雪花算法生成ID
        event.setId(snowflakeIdGenerator.nextId());

        // 基本信息
        event.setProjectName(dto.getProjectName());
        event.setActionType(dto.getActionType());
        event.setPageUrl(dto.getPageUrl());
        event.setOldUrl(dto.getOldUrl());
        
        // 用户信息
        if (dto.getUserInfo() != null) {
            Object userCode = dto.getUserInfo().get("userCode");
            if (userCode != null) {
                event.setUserCode(userCode.toString());
            }
            event.setUserInfo(objectMapper.writeValueAsString(dto.getUserInfo()));
        }
        
        // 时间信息
        event.setEnterTime(dto.getEnterTime());
        event.setLeaveTime(dto.getLeaveTime());
        event.setRemainTime(dto.getRemainTime());
        
        // 性能数据
        event.setDnsTime(dto.getDns());
        event.setTcpTime(dto.getTcp());
        event.setWhiteScreenTime(dto.getWhiteScreenTime());
        event.setDomTime(dto.getDom());
        event.setLoadTime(dto.getLoad());
        
        // 设备信息
        event.setAvailWidth(dto.getAvailWidth());
        event.setAvailHeight(dto.getAvailHeight());
        event.setResolution(dto.getResolution());
        event.setSystemType(dto.getSystemType());
        event.setPhoneVersion(dto.getPhoneVision());
        event.setPhoneBrand(dto.getPhoneBrand());
        
        // 位置信息
        if (dto.getPosition() != null) {
            event.setPositionJson(objectMapper.writeValueAsString(dto.getPosition()));
        }
        
        // 保存页面访问事件
        int result = pageVisitEventMapper.insert(event);
        
        // 保存资源性能数据
        if (result > 0 && dto.getAllResource() != null && !dto.getAllResource().isEmpty()) {
            saveResourcePerformances(event.getId(), dto);
        }
        
        return result > 0;
    }

    /**
     * 保存用户交互事件
     */
    private boolean saveUserInteractionEvent(TrackingEventDTO dto) throws JsonProcessingException {
        UserInteractionEvent event = new UserInteractionEvent();

        // 使用雪花算法生成ID
        event.setId(snowflakeIdGenerator.nextId());

        // 基本信息
        event.setEventId(dto.getId() != null ? dto.getId() : String.valueOf(snowflakeIdGenerator.nextId()));
        event.setProjectName(dto.getProjectName());
        event.setActionType(dto.getActionType());
        event.setPageUrl(dto.getPageUrl());
        
        // 用户信息
        if (dto.getUserInfo() != null) {
            Object userCode = dto.getUserInfo().get("userCode");
            if (userCode != null) {
                event.setUserCode(userCode.toString());
            }
            event.setUserInfo(objectMapper.writeValueAsString(dto.getUserInfo()));
        }
        
        // 交互事件特有信息
        event.setElementText(dto.getElementText());
        event.setElementEvent(dto.getElementEevent());
        event.setImgSrc(dto.getImgSrc());
        event.setBusinessData(dto.getBusinessData());
        
        // 设备信息
        event.setAvailWidth(dto.getAvailWidth());
        event.setAvailHeight(dto.getAvailHeight());
        event.setResolution(dto.getResolution());
        event.setSystemType(dto.getSystemType());
        event.setPhoneVersion(dto.getPhoneVision());
        event.setPhoneBrand(dto.getPhoneBrand());
        
        // 位置信息
        if (dto.getPosition() != null) {
            event.setPositionJson(objectMapper.writeValueAsString(dto.getPosition()));
            // 从position中提取经纬度
            if (dto.getPosition().get("latitude") != null) {
                try {
                    event.setLatitude(new BigDecimal(dto.getPosition().get("latitude").toString()));
                } catch (Exception e) {
                    // 忽略转换错误
                }
            }
            if (dto.getPosition().get("longitude") != null) {
                try {
                    event.setLongitude(new BigDecimal(dto.getPosition().get("longitude").toString()));
                } catch (Exception e) {
                    // 忽略转换错误
                }
            }
        }
        
        // 事件时间（对于交互事件，使用当前时间戳）
        event.setEventTime(System.currentTimeMillis());
        
        return userInteractionEventMapper.insert(event) > 0;
    }

    /**
     * 保存资源性能数据
     */
    private void saveResourcePerformances(Long pageEventId, TrackingEventDTO dto) {
        for (TrackingEventDTO.ResourceDTO resource : dto.getAllResource()) {
            ResourcePerformance performance = new ResourcePerformance();

            // 使用雪花算法生成ID
            performance.setId(snowflakeIdGenerator.nextId());

            performance.setPageEventId(pageEventId);
            performance.setProjectName(dto.getProjectName());
            
            // 用户信息
            if (dto.getUserInfo() != null) {
                Object userCode = dto.getUserInfo().get("userCode");
                if (userCode != null) {
                    performance.setUserCode(userCode.toString());
                }
            }
            
            // 资源信息
            performance.setResourceName(resource.getName());
            performance.setDuration(BigDecimal.valueOf(resource.getDuration()));
            performance.setPageUrl(dto.getPageUrl());
            performance.setEnterTime(dto.getEnterTime());
            
            // 简单的资源类型判断
            String resourceName = resource.getName().toLowerCase();
            if (resourceName.contains(".css")) {
                performance.setResourceType("css");
            } else if (resourceName.contains(".js")) {
                performance.setResourceType("js");
            } else if (resourceName.contains(".png") || resourceName.contains(".jpg") || 
                      resourceName.contains(".jpeg") || resourceName.contains(".gif")) {
                performance.setResourceType("image");
            } else if (resourceName.contains("/api/") || resourceName.contains("api")) {
                performance.setResourceType("api");
            } else if (resourceName.contains("first-paint") || resourceName.contains("first-contentful-paint")) {
                performance.setResourceType("paint");
            } else {
                performance.setResourceType("other");
            }
            
            resourcePerformanceMapper.insert(performance);
        }
    }
}
