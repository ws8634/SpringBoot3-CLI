package com.meeting.booking.repository;

import com.meeting.booking.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 预约数据访问层
 * 提供预约的增删改查和冲突检测操作
 */
@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    /**
     * 查询指定会议室在指定时间段内的预约（排除已取消的）
     */
    @Query("SELECT b FROM Booking b WHERE b.roomId = :roomId AND b.status != 'REJECTED' " +
           "AND ((b.startTime < :endTime AND b.endTime > :startTime))")
    List<Booking> findConflictingBookings(@Param("roomId") Long roomId,
                                          @Param("startTime") LocalDateTime startTime,
                                          @Param("endTime") LocalDateTime endTime);

    /**
     * 查询指定会议室的所有预约
     */
    List<Booking> findByRoomId(Long roomId);

    /**
     * 查询指定状态的预约
     */
    List<Booking> findByStatus(String status);
}
