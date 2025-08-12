package com.example.gatheraction.service.impl;

import com.example.gatheraction.mapper.UserInteractionEventMapper;
import com.example.gatheraction.service.AnalyticsService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class AnalyticsServiceImpl implements AnalyticsService {

    private final UserInteractionEventMapper userInteractionEventMapper;

    public AnalyticsServiceImpl(UserInteractionEventMapper userInteractionEventMapper) {
        this.userInteractionEventMapper = userInteractionEventMapper;
    }

    @Override
    public List<Map<String, Object>> countUsersByProject() {
        return userInteractionEventMapper.countUsersByProject();
    }

    @Override
    public List<Map<String, Object>> countUsersByBusinessData(String projectName) {
        return userInteractionEventMapper.countUsersByBusinessData(projectName);
    }

    @Override
    public List<Map<String, Object>> countUsersBySystemType(String projectName) {
        return userInteractionEventMapper.countUsersBySystemType(projectName);
    }

    @Override
    public List<Map<String, Object>> countUsersByResolution(String projectName) {
        return userInteractionEventMapper.countUsersByResolution(projectName);
    }

    @Override
    public List<Map<String, Object>> countUsersByElementText(String projectName) {
        return userInteractionEventMapper.countUsersByElementText(projectName);
    }

    @Override
    public List<Map<String, Object>> countUsersByPhoneBrand(String projectName) {
        return userInteractionEventMapper.countUsersByPhoneBrand(projectName);
    }

    @Override
    public List<Map<String, Object>> countUsersByPhoneVersion(String projectName) {
        return userInteractionEventMapper.countUsersByPhoneVersion(projectName);
    }

    @Override
    public List<Map<String, Object>> countUsersByHour(String projectName) {
        return userInteractionEventMapper.countUsersByHour(projectName);
    }
}

