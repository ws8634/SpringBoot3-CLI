package com.meeting.booking.service;

import com.meeting.booking.entity.MeetingRoom;
import com.meeting.booking.repository.MeetingRoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * 会议室服务类
 * 提供会议室的增删改查业务逻辑
 */
@Service
public class MeetingRoomService {

    @Autowired
    private MeetingRoomRepository meetingRoomRepository;

    /**
     * 获取所有会议室列表
     *
     * @return 会议室列表
     */
    public List<MeetingRoom> getAllRooms() {
        return meetingRoomRepository.findAll();
    }

    /**
     * 根据ID获取会议室
     *
     * @param id 会议室ID
     * @return 会议室对象
     */
    public Optional<MeetingRoom> getRoomById(Long id) {
        return meetingRoomRepository.findById(id);
    }

    /**
     * 创建会议室
     *
     * @param room 会议室对象
     * @return 创建后的会议室对象
     */
    public MeetingRoom createRoom(MeetingRoom room) {
        return meetingRoomRepository.save(room);
    }

    /**
     * 更新会议室
     *
     * @param id   会议室ID
     * @param room 会议室对象
     * @return 更新后的会议室对象
     */
    public MeetingRoom updateRoom(Long id, MeetingRoom room) {
        Optional<MeetingRoom> existingRoom = meetingRoomRepository.findById(id);
        if (existingRoom.isPresent()) {
            MeetingRoom updatedRoom = existingRoom.get();
            updatedRoom.setName(room.getName());
            updatedRoom.setLocation(room.getLocation());
            updatedRoom.setCapacity(room.getCapacity());
            updatedRoom.setEquipment(room.getEquipment());
            return meetingRoomRepository.save(updatedRoom);
        }
        return null;
    }

    /**
     * 删除会议室
     *
     * @param id 会议室ID
     */
    public void deleteRoom(Long id) {
        meetingRoomRepository.deleteById(id);
    }
}
