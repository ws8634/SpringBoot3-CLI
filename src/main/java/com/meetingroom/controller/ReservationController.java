package com.meetingroom.controller;

import com.meetingroom.entity.Reservation;
import com.meetingroom.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 预约控制器
 */
@RestController
@RequestMapping("/reservation")
public class ReservationController {
    
    @Autowired
    private ReservationService reservationService;
    
    /**
     * 获取所有预约
     */
    @GetMapping
    public List<Reservation> getAllReservations() {
        return reservationService.getAllReservations();
    }
    
    /**
     * 根据ID获取预约
     */
    @GetMapping("/{id}")
    public Reservation getReservationById(@PathVariable Integer id) {
        return reservationService.getReservationById(id);
    }
    
    /**
     * 根据状态获取预约
     */
    @GetMapping("/status/{status}")
    public List<Reservation> getReservationsByStatus(@PathVariable String status) {
        return reservationService.getReservationsByStatus(status);
    }
    
    /**
     * 根据用户ID获取预约
     */
    @GetMapping("/user/{userId}")
    public List<Reservation> getReservationsByUserId(@PathVariable Integer userId) {
        return reservationService.getReservationsByUserId(userId);
    }
    
    /**
     * 添加预约
     */
    @PostMapping
    public Reservation addReservation(@RequestBody Reservation reservation) {
        return reservationService.addReservation(reservation);
    }
    
    /**
     * 更新预约
     */
    @PutMapping("/{id}")
    public Reservation updateReservation(@PathVariable Integer id, @RequestBody Reservation reservation) {
        reservation.setId(id);
        return reservationService.updateReservation(reservation);
    }
    
    /**
     * 审批预约
     */
    @PutMapping("/{id}/approve")
    public Reservation approveReservation(@PathVariable Integer id, @RequestParam boolean approve) {
        return reservationService.approveReservation(id, approve);
    }
    
    /**
     * 删除预约
     */
    @DeleteMapping("/{id}")
    public void deleteReservation(@PathVariable Integer id) {
        reservationService.deleteReservation(id);
    }
}