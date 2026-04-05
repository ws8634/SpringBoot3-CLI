package com.meetingroom.controller;

import com.meetingroom.entity.Notification;
import com.meetingroom.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 通知控制器
 */
@RestController
@RequestMapping("/notification")
public class NotificationController {
    
    @Autowired
    private NotificationService notificationService;
    
    /**
     * 获取所有通知
     */
    @GetMapping
    public List<Notification> getAllNotifications() {
        return notificationService.getAllNotifications();
    }
    
    /**
     * 根据ID获取通知
     */
    @GetMapping("/{id}")
    public Notification getNotificationById(@PathVariable Integer id) {
        return notificationService.getNotificationById(id);
    }
    
    /**
     * 根据用户ID获取通知
     */
    @GetMapping("/user/{userId}")
    public List<Notification> getNotificationsByUserId(@PathVariable Integer userId) {
        return notificationService.getNotificationsByUserId(userId);
    }
    
    /**
     * 获取用户未读通知
     */
    @GetMapping("/user/{userId}/unread")
    public List<Notification> getUnreadNotificationsByUserId(@PathVariable Integer userId) {
        return notificationService.getUnreadNotificationsByUserId(userId);
    }
    
    /**
     * 添加通知
     */
    @PostMapping
    public Notification addNotification(@RequestBody Notification notification) {
        return notificationService.addNotification(notification);
    }
    
    /**
     * 标记通知为已读
     */
    @PutMapping("/{id}/read")
    public Notification markAsRead(@PathVariable Integer id) {
        return notificationService.markAsRead(id);
    }
    
    /**
     * 删除通知
     */
    @DeleteMapping("/{id}")
    public void deleteNotification(@PathVariable Integer id) {
        notificationService.deleteNotification(id);
    }
}