package com.meeting.booking.entity;

import lombok.Data;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 通知实体类
 * 包含通知的基本信息：接收人、内容、类型、状态等
 */
@Data
@Entity
@Table(name = "notification")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 接收人姓名
     */
    @Column(name = "receiver_name", nullable = false, length = 50)
    private String receiverName;

    /**
     * 通知内容
     */
    @Column(nullable = false, length = 500)
    private String content;

    /**
     * 通知类型：APPROVAL(审批通知), REMINDER(会议提醒)
     */
    @Column(name = "notification_type", nullable = false, length = 20)
    private String notificationType;

    /**
     * 关联的预约ID
     */
    @Column(name = "booking_id")
    private Long bookingId;

    /**
     * 通知状态：0(未读), 1(已读)
     */
    @Column(name = "is_read")
    private Integer isRead = 0;

    /**
     * 创建时间
     */
    @Column(name = "create_time")
    private LocalDateTime createTime;

    @PrePersist
    public void prePersist() {
        this.createTime = LocalDateTime.now();
    }
}
