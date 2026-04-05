package com.meeting.booking.repository;

import com.meeting.booking.entity.MeetingRoom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * 会议室数据访问层
 * 提供会议室的增删改查操作
 */
@Repository
public interface MeetingRoomRepository extends JpaRepository<MeetingRoom, Long> {
}
