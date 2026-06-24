package com.sleep.helper.service;

import com.sleep.helper.entity.User;

import java.util.List;

public interface UserService {

    boolean register(User user);

    User login(String username, String password);

    User getById(Long userId);

    User getByUsername(String username);

    List<User> getAll();

    List<User> search(String keyword);

    boolean updateProfile(User user);

    boolean updatePassword(Long userId, String oldPassword, String newPassword);

    boolean updateStatus(Long userId, Integer status);
}
