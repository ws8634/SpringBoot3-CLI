package com.meetingroom.entity;

import lombok.Data;
import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 预约实体类
 */
@Data
@Entity
@Table(name = "reservation")
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Integer roomId;
    private Integer userId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String purpose;
    private String status; // PENDING, APPROVED, REJECTED
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    
    @Transient
    private MeetingRoom meetingRoom;
    @Transient
    private User user;
}