package com.meetingroom.controller;

import com.meetingroom.entity.MeetingRoom;
import com.meetingroom.service.MeetingRoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 会议室控制器
 */
@RestController
@RequestMapping("/meeting-room")
public class MeetingRoomController {
    
    @Autowired
    private MeetingRoomService meetingRoomService;
    
    /**
     * 获取所有会议室
     */
    @GetMapping
    public List<MeetingRoom> getAllRooms() {
        return meetingRoomService.getAllRooms();
    }
    
    /**
     * 根据ID获取会议室
     */
    @GetMapping("/{id}")
    public MeetingRoom getRoomById(@PathVariable Integer id) {
        return meetingRoomService.getRoomById(id);
    }
    
    /**
     * 添加会议室
     */
    @PostMapping
    public MeetingRoom addRoom(@RequestBody MeetingRoom room) {
        return meetingRoomService.addRoom(room);
    }
    
    /**
     * 更新会议室
     */
    @PutMapping("/{id}")
    public MeetingRoom updateRoom(@PathVariable Integer id, @RequestBody MeetingRoom room) {
        room.setId(id);
        return meetingRoomService.updateRoom(room);
    }
    
    /**
     * 删除会议室
     */
    @DeleteMapping("/{id}")
    public void deleteRoom(@PathVariable Integer id) {
        meetingRoomService.deleteRoom(id);
    }
}