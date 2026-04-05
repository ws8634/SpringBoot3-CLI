package com.meetingroom.dao;

import com.meetingroom.entity.Checkin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * 签到数据访问接口
 */
public interface CheckinDao extends JpaRepository<Checkin, Integer> {
    List<Checkin> findByReservationId(Integer reservationId);
    List<Checkin> findByUserId(Integer userId);
}