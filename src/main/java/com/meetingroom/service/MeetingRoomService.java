package com.meetingroom.service;

import com.meetingroom.entity.MeetingRoom;
import com.meetingroom.dao.MeetingRoomDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 会议室服务类
 */
@Service
public class MeetingRoomService {
    
    @Autowired
    private MeetingRoomDao meetingRoomDao;
    
    /**
     * 获取所有会议室
     */
    public List<MeetingRoom> getAllRooms() {
        return meetingRoomDao.findAll();
    }
    
    /**
     * 根据ID获取会议室
     */
    public MeetingRoom getRoomById(Integer id) {
        return meetingRoomDao.findById(id).orElse(null);
    }
    
    /**
     * 添加会议室
     */
    public MeetingRoom addRoom(MeetingRoom room) {
        return meetingRoomDao.save(room);
    }
    
    /**
     * 更新会议室
     */
    public MeetingRoom updateRoom(MeetingRoom room) {
        return meetingRoomDao.save(room);
    }
    
    /**
     * 删除会议室
     */
    public void deleteRoom(Integer id) {
        meetingRoomDao.deleteById(id);
    }
}