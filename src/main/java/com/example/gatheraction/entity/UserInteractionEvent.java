package com.example.gatheraction.entity;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 用户交互事件实体类
 * 对应数据库表：user_interaction_events
 */
public class UserInteractionEvent {

    private Long id;
    private String eventId;
    private String projectName;
    private String userCode;
    private String userInfo;

    // 事件基本信息
    private String actionType;
    private String pageUrl;
    private String elementText;
    private String elementEvent;
    private String imgSrc;
    private String businessData;

    // 设备信息
    private String availWidth;
    private String availHeight;
    private String resolution;
    private String systemType;
    private String phoneBrand;
    private String phoneVersion;

    // 位置信息
    private BigDecimal latitude;
    private BigDecimal longitude;
    private String positionJson;

    // 时间戳
    private Long eventTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

    // 构造函数
    public UserInteractionEvent() {}

    // Getter和Setter方法
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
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

    public String getUserInfo() {
        return userInfo;
    }

    public void setUserInfo(String userInfo) {
        this.userInfo = userInfo;
    }

    public String getActionType() {
        return actionType;
    }

    public void setActionType(String actionType) {
        this.actionType = actionType;
    }

    public String getPageUrl() {
        return pageUrl;
    }

    public void setPageUrl(String pageUrl) {
        this.pageUrl = pageUrl;
    }

    public String getElementText() {
        return elementText;
    }

    public void setElementText(String elementText) {
        this.elementText = elementText;
    }

    public String getElementEvent() {
        return elementEvent;
    }

    public void setElementEvent(String elementEvent) {
        this.elementEvent = elementEvent;
    }

    public String getImgSrc() {
        return imgSrc;
    }

    public void setImgSrc(String imgSrc) {
        this.imgSrc = imgSrc;
    }

    public String getBusinessData() {
        return businessData;
    }

    public void setBusinessData(String businessData) {
        this.businessData = businessData;
    }

    public String getAvailWidth() {
        return availWidth;
    }

    public void setAvailWidth(String availWidth) {
        this.availWidth = availWidth;
    }

    public String getAvailHeight() {
        return availHeight;
    }

    public void setAvailHeight(String availHeight) {
        this.availHeight = availHeight;
    }

    public String getResolution() {
        return resolution;
    }

    public void setResolution(String resolution) {
        this.resolution = resolution;
    }

    public String getSystemType() {
        return systemType;
    }

    public void setSystemType(String systemType) {
        this.systemType = systemType;
    }

    public String getPhoneBrand() {
        return phoneBrand;
    }

    public void setPhoneBrand(String phoneBrand) {
        this.phoneBrand = phoneBrand;
    }

    public String getPhoneVersion() {
        return phoneVersion;
    }

    public void setPhoneVersion(String phoneVersion) {
        this.phoneVersion = phoneVersion;
    }

    public BigDecimal getLatitude() {
        return latitude;
    }

    public void setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
    }

    public BigDecimal getLongitude() {
        return longitude;
    }

    public void setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
    }

    public String getPositionJson() {
        return positionJson;
    }

    public void setPositionJson(String positionJson) {
        this.positionJson = positionJson;
    }

    public Long getEventTime() {
        return eventTime;
    }

    public void setEventTime(Long eventTime) {
        this.eventTime = eventTime;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "UserInteractionEvent{" +
                "id=" + id +
                ", eventId='" + eventId + '\'' +
                ", projectName='" + projectName + '\'' +
                ", userCode='" + userCode + '\'' +
                ", actionType='" + actionType + '\'' +
                ", pageUrl='" + pageUrl + '\'' +
                ", elementText='" + elementText + '\'' +
                ", eventTime=" + eventTime +
                ", createdAt=" + createdAt +
                '}';
    }
}
