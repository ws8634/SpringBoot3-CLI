package com.meeting.booking.service;

import com.meeting.booking.entity.Booking;
import com.meeting.booking.entity.Notification;
import com.meeting.booking.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * 预约服务类
 * 提供预约申请、冲突检测、审批、签到等业务逻辑
 */
@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private NotificationService notificationService;

    /**
     * 获取所有预约列表
     *
     * @return 预约列表
     */
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    /**
     * 根据ID获取预约
     *
     * @param id 预约ID
     * @return 预约对象
     */
    public Optional<Booking> getBookingById(Long id) {
        return bookingRepository.findById(id);
    }

    /**
     * 根据会议室ID获取预约列表
     *
     * @param roomId 会议室ID
     * @return 预约列表
     */
    public List<Booking> getBookingsByRoomId(Long roomId) {
        return bookingRepository.findByRoomId(roomId);
    }

    /**
     * 根据状态获取预约列表
     *
     * @param status 预约状态
     * @return 预约列表
     */
    public List<Booking> getBookingsByStatus(String status) {
        return bookingRepository.findByStatus(status);
    }

    /**
     * 检查预约冲突
     *
     * @param roomId    会议室ID
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return 是否冲突
     */
    public boolean checkConflict(Long roomId, LocalDateTime startTime, LocalDateTime endTime) {
        List<Booking> conflictingBookings = bookingRepository.findConflictingBookings(roomId, startTime, endTime);
        return !conflictingBookings.isEmpty();
    }

    /**
     * 创建预约
     *
     * @param booking 预约对象
     * @return 创建后的预约对象
     */
    @Transactional
    public Booking createBooking(Booking booking) {
        if (checkConflict(booking.getRoomId(), booking.getStartTime(), booking.getEndTime())) {
            throw new RuntimeException("预约冲突：该会议室在指定时间段已被预约");
        }
        Booking savedBooking = bookingRepository.save(booking);
        
        // 发送审批通知
        Notification notification = new Notification();
        notification.setReceiverName("管理员");
        notification.setContent("新预约待审批：" + booking.getBookerName() + "预约了会议室");
        notification.setNotificationType("APPROVAL");
        notification.setBookingId(savedBooking.getId());
        notificationService.createNotification(notification);
        
        return savedBooking;
    }

    /**
     * 审批预约
     *
     * @param id          预约ID
     * @param status      审批状态
     * @param approverName 审批人姓名
     * @param approveNote 审批备注
     * @return 更新后的预约对象
     */
    @Transactional
    public Booking approveBooking(Long id, String status, String approverName, String approveNote) {
        Optional<Booking> optionalBooking = bookingRepository.findById(id);
        if (optionalBooking.isPresent()) {
            Booking booking = optionalBooking.get();
            booking.setStatus(status);
            booking.setApproverName(approverName);
            booking.setApproveTime(LocalDateTime.now());
            booking.setApproveNote(approveNote);
            Booking updatedBooking = bookingRepository.save(booking);
            
            // 发送审批结果通知
            Notification notification = new Notification();
            notification.setReceiverName(booking.getBookerName());
            if ("APPROVED".equals(status)) {
                notification.setContent("您的预约已通过审批，请准时参加会议");
            } else {
                notification.setContent("您的预约被驳回：" + approveNote);
            }
            notification.setNotificationType("APPROVAL");
            notification.setBookingId(id);
            notificationService.createNotification(notification);
            
            return updatedBooking;
        }
        return null;
    }

    /**
     * 签到
     *
     * @param id 预约ID
     * @return 更新后的预约对象
     */
    @Transactional
    public Booking checkIn(Long id) {
        Optional<Booking> optionalBooking = bookingRepository.findById(id);
        if (optionalBooking.isPresent()) {
            Booking booking = optionalBooking.get();
            booking.setCheckInStatus(1);
            booking.setCheckInTime(LocalDateTime.now());
            return bookingRepository.save(booking);
        }
        return null;
    }

    /**
     * 删除预约
     *
     * @param id 预约ID
     */
    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }
}
