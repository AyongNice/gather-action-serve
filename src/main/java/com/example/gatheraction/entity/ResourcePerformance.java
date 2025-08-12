package com.example.gatheraction.entity;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 资源加载性能实体类
 * 对应数据库表：resource_performance
 */
public class ResourcePerformance {

    private Long id;
    private Long pageEventId;
    private String projectName;
    private String userCode;

    // 资源信息
    private String resourceName;
    private String resourceType;
    private BigDecimal duration;

    // 页面基本信息
    private String pageUrl;
    private Long enterTime;

    // 时间戳
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

    // 构造函数
    public ResourcePerformance() {}

    // Getter和Setter方法
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPageEventId() {
        return pageEventId;
    }

    public void setPageEventId(Long pageEventId) {
        this.pageEventId = pageEventId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getUserCode() {
        return userCode;
    }

    public void setUserCode(String userCode) {
        this.userCode = userCode;
    }

    public String getResourceName() {
        return resourceName;
    }

    public void setResourceName(String resourceName) {
        this.resourceName = resourceName;
    }

    public String getResourceType() {
        return resourceType;
    }

    public void setResourceType(String resourceType) {
        this.resourceType = resourceType;
    }

    public BigDecimal getDuration() {
        return duration;
    }

    public void setDuration(BigDecimal duration) {
        this.duration = duration;
    }

    public String getPageUrl() {
        return pageUrl;
    }

    public void setPageUrl(String pageUrl) {
        this.pageUrl = pageUrl;
    }

    public Long getEnterTime() {
        return enterTime;
    }

    public void setEnterTime(Long enterTime) {
        this.enterTime = enterTime;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "ResourcePerformance{" +
                "id=" + id +
                ", pageEventId=" + pageEventId +
                ", projectName='" + projectName + '\'' +
                ", userCode='" + userCode + '\'' +
                ", resourceName='" + resourceName + '\'' +
                ", resourceType='" + resourceType + '\'' +
                ", duration=" + duration +
                ", pageUrl='" + pageUrl + '\'' +
                ", enterTime=" + enterTime +
                ", createdAt=" + createdAt +
                '}';
    }
}
