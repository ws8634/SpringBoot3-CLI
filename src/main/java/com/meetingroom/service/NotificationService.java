package com.meetingroom.service;

import com.meetingroom.entity.Notification;
import com.meetingroom.dao.NotificationDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 通知服务类
 */
@Service
public class NotificationService {
    
    @Autowired
    private NotificationDao notificationDao;
    
    /**
     * 获取所有通知
     */
    public List<Notification> getAllNotifications() {
        return notificationDao.findAll();
    }
    
    /**
     * 根据ID获取通知
     */
    public Notification getNotificationById(Integer id) {
        return notificationDao.findById(id).orElse(null);
    }
    
    /**
     * 根据用户ID获取通知
     */
    public List<Notification> getNotificationsByUserId(Integer userId) {
        return notificationDao.findByUserId(userId);
    }
    
    /**
     * 获取用户未读通知
     */
    public List<Notification> getUnreadNotificationsByUserId(Integer userId) {
        return notificationDao.findByUserIdAndIsReadFalse(userId);
    }
    
    /**
     * 添加通知
     */
    public Notification addNotification(Notification notification) {
        notification.setIsRead(false);
        return notificationDao.save(notification);
    }
    
    /**
     * 标记通知为已读
     */
    public Notification markAsRead(Integer id) {
        Notification notification = notificationDao.findById(id).orElse(null);
        if (notification != null) {
            notification.setIsRead(true);
            return notificationDao.save(notification);
        }
        return null;
    }
    
    /**
     * 删除通知
     */
    public void deleteNotification(Integer id) {
        notificationDao.deleteById(id);
    }
}