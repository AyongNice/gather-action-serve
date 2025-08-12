package com.example.gatheraction.service;

import java.util.List;
import java.util.Map;

public interface AnalyticsService {
    List<Map<String, Object>> countUsersByProject();
    List<Map<String, Object>> countUsersByBusinessData(String projectName);
    List<Map<String, Object>> countUsersBySystemType(String projectName);
    List<Map<String, Object>> countUsersByResolution(String projectName);
    List<Map<String, Object>> countUsersByElementText(String projectName);
    List<Map<String, Object>> countUsersByPhoneBrand(String projectName);
    List<Map<String, Object>> countUsersByPhoneVersion(String projectName);
    List<Map<String, Object>> countUsersByHour(String projectName);
}
