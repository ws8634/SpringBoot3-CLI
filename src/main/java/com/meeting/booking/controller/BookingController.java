package com.meeting.booking.controller;

import com.meeting.booking.entity.Booking;
import com.meeting.booking.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 预约控制器
 * 提供预约管理的REST API接口
 */
@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    /**
     * 获取所有预约列表
     *
     * @return 预约列表
     */
    @GetMapping
    public List<Booking> getAllBookings() {
        return bookingService.getAllBookings();
    }

    /**
     * 根据ID获取预约
     *
     * @param id 预约ID
     * @return 预约对象
     */
    @GetMapping("/{id}")
    public ResponseEntity<Booking> getBookingById(@PathVariable Long id) {
        return bookingService.getBookingById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * 根据会议室ID获取预约列表
     *
     * @param roomId 会议室ID
     * @return 预约列表
     */
    @GetMapping("/room/{roomId}")
    public List<Booking> getBookingsByRoomId(@PathVariable Long roomId) {
        return bookingService.getBookingsByRoomId(roomId);
    }

    /**
     * 根据状态获取预约列表
     *
     * @param status 预约状态
     * @return 预约列表
     */
    @GetMapping("/status/{status}")
    public List<Booking> getBookingsByStatus(@PathVariable String status) {
        return bookingService.getBookingsByStatus(status);
    }

    /**
     * 检查预约冲突
     *
     * @param roomId    会议室ID
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return 是否冲突
     */
    @GetMapping("/check-conflict")
    public ResponseEntity<Map<String, Boolean>> checkConflict(
            @RequestParam Long roomId,
            @RequestParam String startTime,
            @RequestParam String endTime) {
        boolean conflict = bookingService.checkConflict(roomId, 
                LocalDateTime.parse(startTime), 
                LocalDateTime.parse(endTime));
        return ResponseEntity.ok(Map.of("conflict", conflict));
    }

    /**
     * 创建预约
     *
     * @param booking 预约对象
     * @return 创建后的预约对象
     */
    @PostMapping
    public ResponseEntity<?> createBooking(@RequestBody Booking booking) {
        try {
            Booking savedBooking = bookingService.createBooking(booking);
            return ResponseEntity.ok(savedBooking);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * 审批预约
     *
     * @param id          预约ID
     * @param request     审批请求
     * @return 更新后的预约对象
     */
    @PutMapping("/{id}/approve")
    public ResponseEntity<Booking> approveBooking(
            @PathVariable Long id,
            @RequestBody Map<String, String> request) {
        String status = request.get("status");
        String approverName = request.get("approverName");
        String approveNote = request.get("approveNote");
        Booking updatedBooking = bookingService.approveBooking(id, status, approverName, approveNote);
        if (updatedBooking != null) {
            return ResponseEntity.ok(updatedBooking);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * 签到
     *
     * @param id 预约ID
     * @return 更新后的预约对象
     */
    @PutMapping("/{id}/checkin")
    public ResponseEntity<Booking> checkIn(@PathVariable Long id) {
        Booking updatedBooking = bookingService.checkIn(id);
        if (updatedBooking != null) {
            return ResponseEntity.ok(updatedBooking);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * 删除预约
     *
     * @param id 预约ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBooking(@PathVariable Long id) {
        bookingService.deleteBooking(id);
        return ResponseEntity.noContent().build();
    }
}
