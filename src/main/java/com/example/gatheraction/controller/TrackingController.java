package com.example.gatheraction.controller;

import com.example.gatheraction.common.Result;
import com.example.gatheraction.dto.TrackingEventDTO;
import com.example.gatheraction.service.TrackingEventService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 埋点数据控制器
 */
@RestController
public class TrackingController {

    @Autowired
    private TrackingEventService trackingEventService;

    /**
     * 批量新增埋点数据
     * @param events 埋点事件列表
     * @return 响应结果
     */
    @PostMapping("/events/batch")
    public Result<String> batchSaveEvents(@RequestBody @Valid List<TrackingEventDTO> events) {
        try {
            if (events == null || events.isEmpty()) {
                return Result.error("埋点数据不能为空");
            }

            int successCount = trackingEventService.batchSaveTrackingEvents(events);

            if (successCount == events.size()) {
                return Result.success("批量保存成功，共保存 " + successCount + " 条数据");
            } else if (successCount > 0) {
                return Result.success("部分保存成功，成功保存 " + successCount + " 条，总共 " + events.size() + " 条数据");
            } else {
                return Result.error("批量保存失败");
            }
        } catch (Exception e) {
            System.err.println("批量保存埋点数据异常: " + e.getMessage());
            e.printStackTrace();
            return Result.error("服务器内部错误");
        }
    }

    /**
     * 新增单个埋点数据
     * @param event 埋点事件
     * @return 响应结果
     */
    @PostMapping("/event")
    public Result<String> saveEvent(@RequestBody @Valid TrackingEventDTO event) {
        try {
            boolean success = trackingEventService.saveTrackingEvent(event);

            if (success) {
                return Result.success("保存成功");
            } else {
                return Result.error("保存失败");
            }
        } catch (Exception e) {
            System.err.println("保存埋点数据异常: " + e.getMessage());
            e.printStackTrace();
            return Result.error("服务器内部错误");
        }
    }

    /**
     * 健康检查接口
     * @return 响应结果
     */
    @GetMapping("/health")
    public Result<String> health() {
        return Result.success("埋点服务运行正常");
    }
}
