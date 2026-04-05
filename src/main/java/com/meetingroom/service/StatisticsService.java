package com.meetingroom.service;

import com.meetingroom.entity.Reservation;
import com.meetingroom.entity.Checkin;
import com.meetingroom.dao.ReservationDao;
import com.meetingroom.dao.CheckinDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjusters;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 数据统计服务类
 */
@Service
public class StatisticsService {
    
    @Autowired
    private ReservationDao reservationDao;
    
    @Autowired
    private CheckinDao checkinDao;
    
    /**
     * 统计会议室使用情况
     */
    public Map<String, Object> getRoomUsageStatistics() {
        Map<String, Object> statistics = new HashMap<>();
        
        // 获取所有已通过的预约
        List<Reservation> reservations = reservationDao.findByStatus("APPROVED");
        
        // 统计总预约次数
        statistics.put("totalReservations", reservations.size());
        
        // 统计本月预约次数
        LocalDateTime startOfMonth = LocalDate.now().with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay();
        LocalDateTime endOfMonth = LocalDate.now().with(TemporalAdjusters.lastDayOfMonth()).atTime(23, 59, 59);
        long monthlyReservations = reservations.stream()
                .filter(r -> r.getStartTime().isAfter(startOfMonth) && r.getStartTime().isBefore(endOfMonth))
                .count();
        statistics.put("monthlyReservations", monthlyReservations);
        
        // 统计签到率
        List<Checkin> checkins = checkinDao.findAll();
        double checkinRate = reservations.isEmpty() ? 0 : (double) checkins.size() / reservations.size();
        statistics.put("checkinRate", checkinRate);
        
        return statistics;
    }
    
    /**
     * 统计用户预约情况
     */
    public Map<String, Object> getUserReservationStatistics(Integer userId) {
        Map<String, Object> statistics = new HashMap<>();
        
        // 获取用户的所有预约
        List<Reservation> userReservations = reservationDao.findByUserId(userId);
        
        // 统计用户总预约次数
        statistics.put("totalReservations", userReservations.size());
        
        // 统计用户已通过的预约次数
        long approvedReservations = userReservations.stream()
                .filter(r -> "APPROVED".equals(r.getStatus()))
                .count();
        statistics.put("approvedReservations", approvedReservations);
        
        // 统计用户被驳回的预约次数
        long rejectedReservations = userReservations.stream()
                .filter(r -> "REJECTED".equals(r.getStatus()))
                .count();
        statistics.put("rejectedReservations", rejectedReservations);
        
        // 统计用户签到次数
        List<Checkin> userCheckins = checkinDao.findByUserId(userId);
        statistics.put("checkinCount", userCheckins.size());
        
        return statistics;
    }
}