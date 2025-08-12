package com.example.gatheraction.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import jakarta.validation.constraints.NotBlank;

import java.util.List;
import java.util.Map;

/**
 * 埋点事件DTO
 * 用于接收前端传递的埋点数据
 */
public class TrackingEventDTO {

    // 事件基本信息
    @NotBlank(message = "actionType不能为空")
    private String actionType;

    @NotBlank(message = "pageUrl不能为空")
    private String pageUrl;

    @NotBlank(message = "projectName不能为空")
    private String projectName;

    // 用户信息
    private Map<String, Object> userInfo;

    // 页面时间信息 (页面加载/跳转事件)
    @JsonProperty("entetTim")
    private Long enterTime;

    private Long leaveTime;
    private Long remainTime;

    // 页面性能数据 (页面加载事件)
    @JsonProperty("DNS")
    private Long dns;

    @JsonProperty("TCP")
    private Long tcp;

    @JsonProperty("WhitecrSeend")
    private Long whiteScreenTime;

    @JsonProperty("DOM")
    private Long dom;

    @JsonProperty("Load")
    private Long load;

    // 资源加载数据
    private List<ResourceDTO> allResource;

    // 跳转相关 (页面跳转事件)
    @JsonProperty("oldURL")
    private String oldUrl;

    // 交互事件相关 (点击事件)
    private String id; // 事件ID
    private String elementText; // 元素文本
    private String elementEevent; // 元素事件类型

    // 图片点击事件相关
    private String imgSrc; // 图片地址
    private String businessData; // 业务数据

    // 设备信息
    private String availWidth;
    private String availHeight;
    private String resolution;
    private String systemType;
    private String phoneVision;
    private String phoneBrand;

    // 位置信息
    @JsonDeserialize(using = PositionDeserializer.class)
    private Map<String, Object> position;

    // 内部类：资源DTO
    public static class ResourceDTO {
        private String name;
        private Double duration;

        public ResourceDTO() {}

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Double getDuration() {
            return duration;
        }

        public void setDuration(Double duration) {
            this.duration = duration;
        }

        @Override
        public String toString() {
            return "ResourceDTO{" +
                    "name='" + name + '\'' +
                    ", duration=" + duration +
                    '}';
        }
    }

    // 构造函数
    public TrackingEventDTO() {}

    // Getter和Setter方法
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

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public Map<String, Object> getUserInfo() {
        return userInfo;
    }

    public void setUserInfo(Map<String, Object> userInfo) {
        this.userInfo = userInfo;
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

    public Long getDns() {
        return dns;
    }

    public void setDns(Long dns) {
        this.dns = dns;
    }

    public Long getTcp() {
        return tcp;
    }

    public void setTcp(Long tcp) {
        this.tcp = tcp;
    }

    public Long getWhiteScreenTime() {
        return whiteScreenTime;
    }

    public void setWhiteScreenTime(Long whiteScreenTime) {
        this.whiteScreenTime = whiteScreenTime;
    }

    public Long getDom() {
        return dom;
    }

    public void setDom(Long dom) {
        this.dom = dom;
    }

    public Long getLoad() {
        return load;
    }

    public void setLoad(Long load) {
        this.load = load;
    }

    public List<ResourceDTO> getAllResource() {
        return allResource;
    }

    public void setAllResource(List<ResourceDTO> allResource) {
        this.allResource = allResource;
    }

    public String getOldUrl() {
        return oldUrl;
    }

    public void setOldUrl(String oldUrl) {
        this.oldUrl = oldUrl;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getElementText() {
        return elementText;
    }

    public void setElementText(String elementText) {
        this.elementText = elementText;
    }

    public String getElementEevent() {
        return elementEevent;
    }

    public void setElementEevent(String elementEevent) {
        this.elementEevent = elementEevent;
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

    public String getPhoneVision() {
        return phoneVision;
    }

    public void setPhoneVision(String phoneVision) {
        this.phoneVision = phoneVision;
    }

    public String getPhoneBrand() {
        return phoneBrand;
    }

    public void setPhoneBrand(String phoneBrand) {
        this.phoneBrand = phoneBrand;
    }

    public Map<String, Object> getPosition() {
        return position;
    }

    public void setPosition(Map<String, Object> position) {
        this.position = position;
    }

    @Override
    public String toString() {
        return "TrackingEventDTO{" +
                "actionType='" + actionType + '\'' +
                ", pageUrl='" + pageUrl + '\'' +
                ", projectName='" + projectName + '\'' +
                ", enterTime=" + enterTime +
                ", remainTime=" + remainTime +
                ", id='" + id + '\'' +
                ", elementText='" + elementText + '\'' +
                ", imgSrc='" + imgSrc + '\'' +
                '}';
    }
}
