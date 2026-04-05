package com.meetingroom.controller;

import com.meetingroom.service.StatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 统计控制器
 */
@RestController
@RequestMapping("/statistics")
public class StatisticsController {
    
    @Autowired
    private StatisticsService statisticsService;
    
    /**
     * 获取会议室使用统计
     */
    @GetMapping("/room-usage")
    public Map<String, Object> getRoomUsageStatistics() {
        return statisticsService.getRoomUsageStatistics();
    }
    
    /**
     * 获取用户预约统计
     */
    @GetMapping("/user/{userId}")
    public Map<String, Object> getUserReservationStatistics(@PathVariable Integer userId) {
        return statisticsService.getUserReservationStatistics(userId);
    }
}