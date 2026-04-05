package com.meeting.booking.service;

import com.meeting.booking.entity.Notification;
import com.meeting.booking.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * 通知服务类
 * 提供通知的创建、查询、标记已读等业务逻辑
 */
@Service
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    /**
     * 获取所有通知列表
     *
     * @return 通知列表
     */
    public List<Notification> getAllNotifications() {
        return notificationRepository.findAll();
    }

    /**
     * 根据接收人获取通知列表
     *
     * @param receiverName 接收人姓名
     * @return 通知列表
     */
    public List<Notification> getNotificationsByReceiver(String receiverName) {
        return notificationRepository.findByReceiverName(receiverName);
    }

    /**
     * 根据接收人获取未读通知列表
     *
     * @param receiverName 接收人姓名
     * @return 通知列表
     */
    public List<Notification> getUnreadNotificationsByReceiver(String receiverName) {
        return notificationRepository.findByReceiverNameAndIsRead(receiverName, 0);
    }

    /**
     * 创建通知
     *
     * @param notification 通知对象
     * @return 创建后的通知对象
     */
    public Notification createNotification(Notification notification) {
        return notificationRepository.save(notification);
    }

    /**
     * 标记通知为已读
     *
     * @param id 通知ID
     * @return 更新后的通知对象
     */
    public Notification markAsRead(Long id) {
        Optional<Notification> optionalNotification = notificationRepository.findById(id);
        if (optionalNotification.isPresent()) {
            Notification notification = optionalNotification.get();
            notification.setIsRead(1);
            return notificationRepository.save(notification);
        }
        return null;
    }

    /**
     * 删除通知
     *
     * @param id 通知ID
     */
    public void deleteNotification(Long id) {
        notificationRepository.deleteById(id);
    }
}
