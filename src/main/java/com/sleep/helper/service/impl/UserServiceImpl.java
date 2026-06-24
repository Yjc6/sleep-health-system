package com.sleep.helper.service.impl;

import com.sleep.helper.entity.User;
import com.sleep.helper.mapper.UserMapper;
import com.sleep.helper.service.UserService;
import com.sleep.helper.util.MD5Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public boolean register(User user) {
        User exist = userMapper.selectByUsername(user.getUsername());
        if (exist != null) {
            return false;
        }
        user.setPassword(MD5Util.md5(user.getPassword()));
        user.setStatus(1);
        user.setTargetSleep(user.getTargetSleep() != null ? user.getTargetSleep() : 8.0);
        user.setCreateTime(new Date());
        return userMapper.insert(user) > 0;
    }

    @Override
    public User login(String username, String password) {
        User user = userMapper.selectByUsername(username);
        if (user != null && MD5Util.verify(password, user.getPassword())) {
            if (user.getStatus() == 0) {
                return null;
            }
            return user;
        }
        return null;
    }

    @Override
    public User getById(Long userId) {
        return userMapper.selectById(userId);
    }

    @Override
    public User getByUsername(String username) {
        return userMapper.selectByUsername(username);
    }

    @Override
    public List<User> getAll() {
        return userMapper.selectAll();
    }

    @Override
    public List<User> search(String keyword) {
        return userMapper.selectByKeyword(keyword);
    }

    @Override
    public boolean updateProfile(User user) {
        user.setUpdateTime(new Date());
        return userMapper.updateById(user) > 0;
    }

    @Override
    public boolean updatePassword(Long userId, String oldPassword, String newPassword) {
        User user = userMapper.selectById(userId);
        if (user == null || !MD5Util.verify(oldPassword, user.getPassword())) {
            return false;
        }
        return userMapper.updatePassword(userId, MD5Util.md5(newPassword)) > 0;
    }

    @Override
    public boolean updateStatus(Long userId, Integer status) {
        return userMapper.updateStatus(userId, status) > 0;
    }
}
