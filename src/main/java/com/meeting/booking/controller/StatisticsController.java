package com.meeting.booking.controller;

import com.meeting.booking.service.StatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 统计控制器
 * 提供数据统计的REST API接口
 */
@RestController
@RequestMapping("/api/statistics")
@CrossOrigin(origins = "*")
public class StatisticsController {

    @Autowired
    private StatisticsService statisticsService;

    /**
     * 获取会议室使用统计
     *
     * @return 统计数据列表
     */
    @GetMapping("/room-usage")
    public List<Map<String, Object>> getRoomUsageStatistics() {
        return statisticsService.getRoomUsageStatistics();
    }

    /**
     * 获取预约状态统计
     *
     * @return 统计数据
     */
    @GetMapping("/booking-status")
    public Map<String, Object> getBookingStatusStatistics() {
        return statisticsService.getBookingStatusStatistics();
    }

    /**
     * 获取签到统计
     *
     * @return 统计数据
     */
    @GetMapping("/checkin")
    public Map<String, Object> getCheckInStatistics() {
        return statisticsService.getCheckInStatistics();
    }
}
