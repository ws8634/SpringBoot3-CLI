package com.meetingroom.dao;

import com.meetingroom.entity.MeetingRoom;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 会议室数据访问接口
 */
public interface MeetingRoomDao extends JpaRepository<MeetingRoom, Integer> {
}