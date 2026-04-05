package com.meeting.booking.repository;

import com.meeting.booking.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 通知数据访问层
 * 提供通知的增删改查操作
 */
@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    /**
     * 查询指定接收人的所有通知
     */
    List<Notification> findByReceiverName(String receiverName);

    /**
     * 查询指定接收人的未读通知
     */
    List<Notification> findByReceiverNameAndIsRead(String receiverName, Integer isRead);
}
