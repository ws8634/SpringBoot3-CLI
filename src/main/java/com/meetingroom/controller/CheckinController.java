package com.meetingroom.controller;

import com.meetingroom.entity.Checkin;
import com.meetingroom.service.CheckinService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 签到控制器
 */
@RestController
@RequestMapping("/checkin")
public class CheckinController {
    
    @Autowired
    private CheckinService checkinService;
    
    /**
     * 获取所有签到记录
     */
    @GetMapping
    public List<Checkin> getAllCheckins() {
        return checkinService.getAllCheckins();
    }
    
    /**
     * 根据ID获取签到记录
     */
    @GetMapping("/{id}")
    public Checkin getCheckinById(@PathVariable Integer id) {
        return checkinService.getCheckinById(id);
    }
    
    /**
     * 根据预约ID获取签到记录
     */
    @GetMapping("/reservation/{reservationId}")
    public List<Checkin> getCheckinsByReservationId(@PathVariable Integer reservationId) {
        return checkinService.getCheckinsByReservationId(reservationId);
    }
    
    /**
     * 根据用户ID获取签到记录
     */
    @GetMapping("/user/{userId}")
    public List<Checkin> getCheckinsByUserId(@PathVariable Integer userId) {
        return checkinService.getCheckinsByUserId(userId);
    }
    
    /**
     * 添加签到记录
     */
    @PostMapping
    public Checkin addCheckin(@RequestBody Checkin checkin) {
        return checkinService.addCheckin(checkin);
    }
    
    /**
     * 删除签到记录
     */
    @DeleteMapping("/{id}")
    public void deleteCheckin(@PathVariable Integer id) {
        checkinService.deleteCheckin(id);
    }
}