package com.example.gatheraction.controller;

import com.example.gatheraction.common.Result;
import com.example.gatheraction.service.AnalyticsService;
import com.example.gatheraction.dto.ChartDataResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/analytics/users")
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    public AnalyticsController(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    // 1. 按项目名纬度统计人数
    @GetMapping("/by-project")
    public Result<ChartDataResponse> countByProject() {
        List<Map<String, Object>> rows = analyticsService.countUsersByProject();
        ChartDataResponse chart = toChart(rows);
        return Result.success(chart);
    }

    // 2. 按 business_data 统计人数
    @GetMapping("/by-business-data")
    public Result<ChartDataResponse> countByBusinessData(@RequestParam("project") String projectName) {
        return Result.success(toChart(analyticsService.countUsersByBusinessData(projectName)));
    }

    // 3. 按 system_type 统计人数
    @GetMapping("/by-system-type")
    public Result<ChartDataResponse> countBySystemType(@RequestParam("project") String projectName) {
        return Result.success(toChart(analyticsService.countUsersBySystemType(projectName)));
    }

    // 4. 按 resolution 统计人数
    @GetMapping("/by-resolution")
    public Result<ChartDataResponse> countByResolution(@RequestParam("project") String projectName) {
        return Result.success(toChart(analyticsService.countUsersByResolution(projectName)));
    }

    // 5. 按 element_text 统计人数
    @GetMapping("/by-element-text")
    public Result<ChartDataResponse> countByElementText(@RequestParam("project") String projectName) {
        return Result.success(toChart(analyticsService.countUsersByElementText(projectName)));
    }

    // 6. 按 phone_brand 统计人数
    @GetMapping("/by-phone-brand")
    public Result<ChartDataResponse> countByPhoneBrand(@RequestParam("project") String projectName) {
        return Result.success(toChart(analyticsService.countUsersByPhoneBrand(projectName)));
    }

    // 7. 按 phone_version 统计人数
    @GetMapping("/by-phone-version")
    public Result<ChartDataResponse> countByPhoneVersion(@RequestParam("project") String projectName) {
        return Result.success(toChart(analyticsService.countUsersByPhoneVersion(projectName)));
    }

    // 8. 按 24小时纬度统计人数
    @GetMapping("/by-hour")
    public Result<ChartDataResponse> countByHour(@RequestParam("project") String projectName) {
        return Result.success(toChart(analyticsService.countUsersByHour(projectName)));
    }
    private ChartDataResponse toChart(List<Map<String, Object>> rows) {
        List<String> x = new java.util.ArrayList<>();
        List<Long> y = new java.util.ArrayList<>();
        if (rows != null) {
            for (Map<String, Object> row : rows) {
                Object key = row.containsKey("label") ? row.get("label") : row.get("key");
                Object value = row.get("value");
                x.add(key == null ? "" : String.valueOf(key));
                if (value instanceof Number) {
                    y.add(((Number) value).longValue());
                } else if (value != null) {
                    try {
                        y.add(Long.parseLong(String.valueOf(value)));
                    } catch (NumberFormatException e) {
                        y.add(0L);
                    }
                } else {
                    y.add(0L);
                }
            }
        }
        return new ChartDataResponse(x, y);
    }
}

