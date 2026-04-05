package com.meeting.booking.entity;

import lombok.Data;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 会议室实体类
 * 包含会议室的基本信息：名称、位置、容量、设备等
 */
@Data
@Entity
@Table(name = "meeting_room")
public class MeetingRoom {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 会议室名称
     */
    @Column(nullable = false, length = 100)
    private String name;

    /**
     * 会议室位置
     */
    @Column(length = 200)
    private String location;

    /**
     * 容纳人数
     */
    @Column(nullable = false)
    private Integer capacity;

    /**
     * 设备列表（JSON格式）
     */
    @Column(length = 500)
    private String equipment;

    /**
     * 创建时间
     */
    @Column(name = "create_time")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @Column(name = "update_time")
    private LocalDateTime updateTime;

    @PrePersist
    public void prePersist() {
        this.createTime = LocalDateTime.now();
        this.updateTime = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        this.updateTime = LocalDateTime.now();
    }
}
