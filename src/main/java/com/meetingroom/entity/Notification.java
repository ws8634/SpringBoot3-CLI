package com.meetingroom.entity;

import lombok.Data;
import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 通知实体类
 */
@Data
@Entity
@Table(name = "notification")
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Integer userId;
    private String type; // APPROVAL_RESULT, MEETING_REMINDER
    private String content;
    private Boolean isRead;
    private LocalDateTime createTime;
    
    @Transient
    private User user;
}