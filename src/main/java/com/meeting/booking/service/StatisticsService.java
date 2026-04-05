package com.meeting.booking.service;

import com.meeting.booking.entity.Booking;
import com.meeting.booking.entity.MeetingRoom;
import com.meeting.booking.repository.BookingRepository;
import com.meeting.booking.repository.MeetingRoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 统计服务类
 * 提供会议室使用统计等业务逻辑
 */
@Service
public class StatisticsService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private MeetingRoomRepository meetingRoomRepository;

    /**
     * 获取会议室使用统计
     *
     * @return 统计数据列表
     */
    public List<Map<String, Object>> getRoomUsageStatistics() {
        List<MeetingRoom> rooms = meetingRoomRepository.findAll();
        List<Booking> bookings = bookingRepository.findAll();
        
        List<Map<String, Object>> statistics = new ArrayList<>();
        
        for (MeetingRoom room : rooms) {
            Map<String, Object> stat = new HashMap<>();
            stat.put("roomId", room.getId());
            stat.put("roomName", room.getName());
            stat.put("totalBookings", 0);
            stat.put("approvedBookings", 0);
            stat.put("rejectedBookings", 0);
            stat.put("pendingBookings", 0);
            stat.put("checkInCount", 0);
            
            for (Booking booking : bookings) {
                if (booking.getRoomId().equals(room.getId())) {
                    stat.put("totalBookings", ((Integer) stat.get("totalBookings")) + 1);
                    
                    if ("APPROVED".equals(booking.getStatus())) {
                        stat.put("approvedBookings", ((Integer) stat.get("approvedBookings")) + 1);
                    } else if ("REJECTED".equals(booking.getStatus())) {
                        stat.put("rejectedBookings", ((Integer) stat.get("rejectedBookings")) + 1);
                    } else if ("PENDING".equals(booking.getStatus())) {
                        stat.put("pendingBookings", ((Integer) stat.get("pendingBookings")) + 1);
                    }
                    
                    if (booking.getCheckInStatus() != null && booking.getCheckInStatus() == 1) {
                        stat.put("checkInCount", ((Integer) stat.get("checkInCount")) + 1);
                    }
                }
            }
            
            statistics.add(stat);
        }
        
        return statistics;
    }

    /**
     * 获取预约状态统计
     *
     * @return 统计数据
     */
    public Map<String, Object> getBookingStatusStatistics() {
        List<Booking> bookings = bookingRepository.findAll();
        
        Map<String, Object> stat = new HashMap<>();
        stat.put("total", bookings.size());
        stat.put("pending", 0);
        stat.put("approved", 0);
        stat.put("rejected", 0);
        
        for (Booking booking : bookings) {
            if ("APPROVED".equals(booking.getStatus())) {
                stat.put("approved", ((Integer) stat.get("approved")) + 1);
            } else if ("REJECTED".equals(booking.getStatus())) {
                stat.put("rejected", ((Integer) stat.get("rejected")) + 1);
            } else if ("PENDING".equals(booking.getStatus())) {
                stat.put("pending", ((Integer) stat.get("pending")) + 1);
            }
        }
        
        return stat;
    }

    /**
     * 获取签到统计
     *
     * @return 统计数据
     */
    public Map<String, Object> getCheckInStatistics() {
        List<Booking> bookings = bookingRepository.findAll();
        
        Map<String, Object> stat = new HashMap<>();
        stat.put("totalBookings", bookings.size());
        stat.put("checkInCount", 0);
        stat.put("noCheckInCount", 0);
        
        for (Booking booking : bookings) {
            if (booking.getCheckInStatus() != null && booking.getCheckInStatus() == 1) {
                stat.put("checkInCount", ((Integer) stat.get("checkInCount")) + 1);
            } else {
                stat.put("noCheckInCount", ((Integer) stat.get("noCheckInCount")) + 1);
            }
        }
        
        return stat;
    }
}
