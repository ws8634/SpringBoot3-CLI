package com.meetingroom.service;

import com.meetingroom.entity.Reservation;
import com.meetingroom.dao.ReservationDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 预约服务类
 */
@Service
public class ReservationService {
    
    @Autowired
    private ReservationDao reservationDao;
    
    /**
     * 获取所有预约
     */
    public List<Reservation> getAllReservations() {
        return reservationDao.findAll();
    }
    
    /**
     * 根据ID获取预约
     */
    public Reservation getReservationById(Integer id) {
        return reservationDao.findById(id).orElse(null);
    }
    
    /**
     * 根据状态获取预约
     */
    public List<Reservation> getReservationsByStatus(String status) {
        return reservationDao.findByStatus(status);
    }
    
    /**
     * 根据用户ID获取预约
     */
    public List<Reservation> getReservationsByUserId(Integer userId) {
        return reservationDao.findByUserId(userId);
    }
    
    /**
     * 检查预约冲突
     */
    public boolean checkConflict(Integer roomId, LocalDateTime startTime, LocalDateTime endTime, Integer reservationId) {
        int count = reservationDao.countConflictingReservations(roomId, startTime, endTime, reservationId);
        return count > 0;
    }
    
    /**
     * 添加预约
     */
    public Reservation addReservation(Reservation reservation) {
        // 检查冲突
        if (checkConflict(reservation.getRoomId(), reservation.getStartTime(), reservation.getEndTime(), null)) {
            throw new RuntimeException("预约时间冲突");
        }
        reservation.setStatus("PENDING");
        return reservationDao.save(reservation);
    }
    
    /**
     * 更新预约
     */
    public Reservation updateReservation(Reservation reservation) {
        // 检查冲突
        if (checkConflict(reservation.getRoomId(), reservation.getStartTime(), reservation.getEndTime(), reservation.getId())) {
            throw new RuntimeException("预约时间冲突");
        }
        return reservationDao.save(reservation);
    }
    
    /**
     * 审批预约
     */
    public Reservation approveReservation(Integer id, boolean approve) {
        Reservation reservation = reservationDao.findById(id).orElse(null);
        if (reservation == null) {
            throw new RuntimeException("预约不存在");
        }
        reservation.setStatus(approve ? "APPROVED" : "REJECTED");
        return reservationDao.save(reservation);
    }
    
    /**
     * 删除预约
     */
    public void deleteReservation(Integer id) {
        reservationDao.deleteById(id);
    }
}