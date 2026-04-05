package com.meeting.booking.controller;

import com.meeting.booking.entity.Notification;
import com.meeting.booking.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 通知控制器
 * 提供通知管理的REST API接口
 */
@RestController
@RequestMapping("/api/notifications")
@CrossOrigin(origins = "*")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    /**
     * 获取所有通知列表
     *
     * @return 通知列表
     */
    @GetMapping
    public List<Notification> getAllNotifications() {
        return notificationService.getAllNotifications();
    }

    /**
     * 根据接收人获取通知列表
     *
     * @param receiverName 接收人姓名
     * @return 通知列表
     */
    @GetMapping("/receiver/{receiverName}")
    public List<Notification> getNotificationsByReceiver(@PathVariable String receiverName) {
        return notificationService.getNotificationsByReceiver(receiverName);
    }

    /**
     * 根据接收人获取未读通知列表
     *
     * @param receiverName 接收人姓名
     * @return 通知列表
     */
    @GetMapping("/receiver/{receiverName}/unread")
    public List<Notification> getUnreadNotificationsByReceiver(@PathVariable String receiverName) {
        return notificationService.getUnreadNotificationsByReceiver(receiverName);
    }

    /**
     * 创建通知
     *
     * @param notification 通知对象
     * @return 创建后的通知对象
     */
    @PostMapping
    public Notification createNotification(@RequestBody Notification notification) {
        return notificationService.createNotification(notification);
    }

    /**
     * 标记通知为已读
     *
     * @param id 通知ID
     * @return 更新后的通知对象
     */
    @PutMapping("/{id}/read")
    public ResponseEntity<Notification> markAsRead(@PathVariable Long id) {
        Notification updatedNotification = notificationService.markAsRead(id);
        if (updatedNotification != null) {
            return ResponseEntity.ok(updatedNotification);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * 删除通知
     *
     * @param id 通知ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNotification(@PathVariable Long id) {
        notificationService.deleteNotification(id);
        return ResponseEntity.noContent().build();
    }
}
