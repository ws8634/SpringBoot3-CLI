package com.meetingroom.dao;

import com.meetingroom.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 预约数据访问接口
 */
public interface ReservationDao extends JpaRepository<Reservation, Integer> {
    
    /**
     * 检查预约冲突
     */
    @Query("SELECT COUNT(*) FROM Reservation r WHERE r.roomId = :roomId AND r.status = 'APPROVED' AND " +
           "((r.startTime < :endTime AND r.endTime > :startTime)) AND r.id != :reservationId")
    int countConflictingReservations(@Param("roomId") Integer roomId,
                                    @Param("startTime") LocalDateTime startTime,
                                    @Param("endTime") LocalDateTime endTime,
                                    @Param("reservationId") Integer reservationId);
    
    /**
     * 根据状态查询预约
     */
    List<Reservation> findByStatus(String status);
    
    /**
     * 根据用户ID查询预约
     */
    List<Reservation> findByUserId(Integer userId);
    
    /**
     * 根据会议室ID查询预约
     */
    List<Reservation> findByRoomId(Integer roomId);
}