package com.meetingroom.service;

import com.meetingroom.entity.Checkin;
import com.meetingroom.dao.CheckinDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 签到服务类
 */
@Service
public class CheckinService {
    
    @Autowired
    private CheckinDao checkinDao;
    
    /**
     * 获取所有签到记录
     */
    public List<Checkin> getAllCheckins() {
        return checkinDao.findAll();
    }
    
    /**
     * 根据ID获取签到记录
     */
    public Checkin getCheckinById(Integer id) {
        return checkinDao.findById(id).orElse(null);
    }
    
    /**
     * 根据预约ID获取签到记录
     */
    public List<Checkin> getCheckinsByReservationId(Integer reservationId) {
        return checkinDao.findByReservationId(reservationId);
    }
    
    /**
     * 根据用户ID获取签到记录
     */
    public List<Checkin> getCheckinsByUserId(Integer userId) {
        return checkinDao.findByUserId(userId);
    }
    
    /**
     * 添加签到记录
     */
    public Checkin addCheckin(Checkin checkin) {
        return checkinDao.save(checkin);
    }
    
    /**
     * 删除签到记录
     */
    public void deleteCheckin(Integer id) {
        checkinDao.deleteById(id);
    }
}