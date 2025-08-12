package com.example.gatheraction.service;

import com.example.gatheraction.dto.TrackingEventDTO;

import java.util.List;

/**
 * 埋点事件服务接口
 */
public interface TrackingEventService {

    /**
     * 批量保存埋点事件数据
     * @param events 埋点事件列表
     * @return 保存成功的数量
     */
    int batchSaveTrackingEvents(List<TrackingEventDTO> events);

    /**
     * 保存单个埋点事件数据
     * @param event 埋点事件
     * @return 是否保存成功
     */
    boolean saveTrackingEvent(TrackingEventDTO event);
}
