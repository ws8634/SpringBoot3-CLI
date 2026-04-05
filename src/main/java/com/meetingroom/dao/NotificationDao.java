package com.meetingroom.dao;

import com.meetingroom.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * 通知数据访问接口
 */
public interface NotificationDao extends JpaRepository<Notification, Integer> {
    List<Notification> findByUserId(Integer userId);
    List<Notification> findByUserIdAndIsReadFalse(Integer userId);
}