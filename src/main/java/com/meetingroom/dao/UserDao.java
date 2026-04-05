package com.meetingroom.dao;

import com.meetingroom.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 用户数据访问接口
 */
public interface UserDao extends JpaRepository<User, Integer> {
    User findByUsername(String username);
}