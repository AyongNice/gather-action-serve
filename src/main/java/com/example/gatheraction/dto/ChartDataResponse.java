package com.example.gatheraction.dto;

import java.util.List;

/**
 * 通用图表数据返回：x 为 X 轴标签数组（字符串），y 为指标数据数组（数字）
 */
public class ChartDataResponse {
    private List<String> x;
    private List<Long> y;

    public ChartDataResponse() {}

    public ChartDataResponse(List<String> x, List<Long> y) {
        this.x = x;
        this.y = y;
    }

    public List<String> getX() {
        return x;
    }

    public void setX(List<String> x) {
        this.x = x;
    }

    public List<Long> getY() {
        return y;
    }

    public void setY(List<Long> y) {
        this.y = y;
    }
}
