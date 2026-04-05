package com.meetingroom.service;

import com.meetingroom.entity.User;
import com.meetingroom.dao.UserDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 用户服务类
 */
@Service
public class UserService {
    
    @Autowired
    private UserDao userDao;
    
    /**
     * 获取所有用户
     */
    public List<User> getAllUsers() {
        return userDao.findAll();
    }
    
    /**
     * 根据ID获取用户
     */
    public User getUserById(Integer id) {
        return userDao.findById(id).orElse(null);
    }
    
    /**
     * 根据用户名获取用户
     */
    public User getUserByUsername(String username) {
        return userDao.findByUsername(username);
    }
    
    /**
     * 添加用户
     */
    public User addUser(User user) {
        return userDao.save(user);
    }
    
    /**
     * 更新用户
     */
    public User updateUser(User user) {
        return userDao.save(user);
    }
    
    /**
     * 删除用户
     */
    public void deleteUser(Integer id) {
        userDao.deleteById(id);
    }
}