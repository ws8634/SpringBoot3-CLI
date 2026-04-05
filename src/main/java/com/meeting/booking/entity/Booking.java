package com.meeting.booking.entity;

import lombok.Data;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 预约实体类
 * 包含预约的基本信息：会议室、时间段、事由、状态等
 */
@Data
@Entity
@Table(name = "booking")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 会议室ID
     */
    @Column(name = "room_id", nullable = false)
    private Long roomId;

    /**
     * 预约人姓名
     */
    @Column(name = "booker_name", nullable = false, length = 50)
    private String bookerName;

    /**
     * 预约人联系方式
     */
    @Column(name = "booker_phone", length = 20)
    private String bookerPhone;

    /**
     * 会议事由
     */
    @Column(length = 500)
    private String reason;

    /**
     * 开始时间
     */
    @Column(name = "start_time", nullable = false)
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    @Column(name = "end_time", nullable = false)
    private LocalDateTime endTime;

    /**
     * 预约状态：PENDING(待审批), APPROVED(已通过), REJECTED(已驳回)
     */
    @Column(nullable = false, length = 20)
    private String status;

    /**
     * 审批人姓名
     */
    @Column(name = "approver_name", length = 50)
    private String approverName;

    /**
     * 审批时间
     */
    @Column(name = "approve_time")
    private LocalDateTime approveTime;

    /**
     * 审批备注
     */
    @Column(name = "approve_note", length = 200)
    private String approveNote;

    /**
     * 签到状态：0(未签到), 1(已签到)
     */
    @Column(name = "check_in_status")
    private Integer checkInStatus = 0;

    /**
     * 签到时间
     */
    @Column(name = "check_in_time")
    private LocalDateTime checkInTime;

    /**
     * 创建时间
     */
    @Column(name = "create_time")
    private LocalDateTime createTime;

    @PrePersist
    public void prePersist() {
        this.createTime = LocalDateTime.now();
        if (this.status == null) {
            this.status = "PENDING";
        }
    }
}
