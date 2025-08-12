package com.example.gatheraction.controller;

import com.example.gatheraction.dto.TrackingEventDTO;
import com.example.gatheraction.service.TrackingEventService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TrackingController.class)
public class TrackingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TrackingEventService trackingEventService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testHealthCheck() throws Exception {
        mockMvc.perform(get("/api/tracking/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("埋点服务运行正常"));
    }

    @Test
    public void testSaveEvent() throws Exception {
        // 准备测试数据
        TrackingEventDTO event = new TrackingEventDTO();
        event.setActionType("click");
        event.setPageUrl("http://test.com");
        event.setProjectName("测试项目");
        
        Map<String, Object> userInfo = new HashMap<>();
        userInfo.put("userCode", "test123");
        event.setUserInfo(userInfo);

        // Mock服务层
        when(trackingEventService.saveTrackingEvent(any(TrackingEventDTO.class))).thenReturn(true);

        // 执行测试
        mockMvc.perform(post("/api/tracking/event")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(event)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("保存成功"));
    }

    @Test
    public void testBatchSaveEvents() throws Exception {
        // 准备测试数据
        TrackingEventDTO event1 = new TrackingEventDTO();
        event1.setActionType("pageLoad");
        event1.setPageUrl("http://test.com/page1");
        event1.setProjectName("测试项目");

        TrackingEventDTO event2 = new TrackingEventDTO();
        event2.setActionType("click");
        event2.setPageUrl("http://test.com/page2");
        event2.setProjectName("测试项目");

        // Mock服务层
        when(trackingEventService.batchSaveTrackingEvents(anyList())).thenReturn(2);

        // 执行测试
        mockMvc.perform(post("/api/tracking/events/batch")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(Arrays.asList(event1, event2))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("批量保存成功，共保存 2 条数据"));
    }

    @Test
    public void testSaveEventWithEmptyData() throws Exception {
        mockMvc.perform(post("/api/tracking/events/batch")
                .contentType(MediaType.APPLICATION_JSON)
                .content("[]"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.message").value("埋点数据不能为空"));
    }
}
