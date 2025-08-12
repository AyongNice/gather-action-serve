package com.example.gatheraction.entity;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 页面访问事件实体类
 * 对应数据库表：page_visit_events
 */
public class PageVisitEvent {

    private Long id;
    private String projectName;
    private String userCode;
    private String userInfo;

    // 页面基本信息
    private String actionType;
    private String pageUrl;
    private String oldUrl;

    // 页面时间信息
    private Long enterTime;
    private Long leaveTime;
    private Long remainTime;

    // 页面性能数据
    private Long dnsTime;
    private Long tcpTime;
    private Long whiteScreenTime;
    private Long domTime;
    private Long loadTime;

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
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

    // 构造函数
    public PageVisitEvent() {}

    // Getter和Setter方法
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getOldUrl() {
        return oldUrl;
    }

    public void setOldUrl(String oldUrl) {
        this.oldUrl = oldUrl;
    }

    public Long getEnterTime() {
        return enterTime;
    }

    public void setEnterTime(Long enterTime) {
        this.enterTime = enterTime;
    }

    public Long getLeaveTime() {
        return leaveTime;
    }

    public void setLeaveTime(Long leaveTime) {
        this.leaveTime = leaveTime;
    }

    public Long getRemainTime() {
        return remainTime;
    }

    public void setRemainTime(Long remainTime) {
        this.remainTime = remainTime;
    }

    public Long getDnsTime() {
        return dnsTime;
    }

    public void setDnsTime(Long dnsTime) {
        this.dnsTime = dnsTime;
    }

    public Long getTcpTime() {
        return tcpTime;
    }

    public void setTcpTime(Long tcpTime) {
        this.tcpTime = tcpTime;
    }

    public Long getWhiteScreenTime() {
        return whiteScreenTime;
    }

    public void setWhiteScreenTime(Long whiteScreenTime) {
        this.whiteScreenTime = whiteScreenTime;
    }

    public Long getDomTime() {
        return domTime;
    }

    public void setDomTime(Long domTime) {
        this.domTime = domTime;
    }

    public Long getLoadTime() {
        return loadTime;
    }

    public void setLoadTime(Long loadTime) {
        this.loadTime = loadTime;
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

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "PageVisitEvent{" +
                "id=" + id +
                ", projectName='" + projectName + '\'' +
                ", userCode='" + userCode + '\'' +
                ", actionType='" + actionType + '\'' +
                ", pageUrl='" + pageUrl + '\'' +
                ", enterTime=" + enterTime +
                ", remainTime=" + remainTime +
                ", createdAt=" + createdAt +
                '}';
    }
}
