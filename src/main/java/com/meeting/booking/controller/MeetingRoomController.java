package com.meeting.booking.controller;

import com.meeting.booking.entity.MeetingRoom;
import com.meeting.booking.service.MeetingRoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 会议室控制器
 * 提供会议室管理的REST API接口
 */
@RestController
@RequestMapping("/api/rooms")
@CrossOrigin(origins = "*")
public class MeetingRoomController {

    @Autowired
    private MeetingRoomService meetingRoomService;

    /**
     * 获取所有会议室列表
     *
     * @return 会议室列表
     */
    @GetMapping
    public List<MeetingRoom> getAllRooms() {
        return meetingRoomService.getAllRooms();
    }

    /**
     * 根据ID获取会议室
     *
     * @param id 会议室ID
     * @return 会议室对象
     */
    @GetMapping("/{id}")
    public ResponseEntity<MeetingRoom> getRoomById(@PathVariable Long id) {
        return meetingRoomService.getRoomById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * 创建会议室
     *
     * @param room 会议室对象
     * @return 创建后的会议室对象
     */
    @PostMapping
    public MeetingRoom createRoom(@RequestBody MeetingRoom room) {
        return meetingRoomService.createRoom(room);
    }

    /**
     * 更新会议室
     *
     * @param id   会议室ID
     * @param room 会议室对象
     * @return 更新后的会议室对象
     */
    @PutMapping("/{id}")
    public ResponseEntity<MeetingRoom> updateRoom(@PathVariable Long id, @RequestBody MeetingRoom room) {
        MeetingRoom updatedRoom = meetingRoomService.updateRoom(id, room);
        if (updatedRoom != null) {
            return ResponseEntity.ok(updatedRoom);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * 删除会议室
     *
     * @param id 会议室ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRoom(@PathVariable Long id) {
        meetingRoomService.deleteRoom(id);
        return ResponseEntity.noContent().build();
    }
}
