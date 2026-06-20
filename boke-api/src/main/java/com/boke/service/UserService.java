package com.boke.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.boke.entity.User;

public interface UserService extends IService<User> {
    String login(String username, String password);
    User getCurrentUser(Long userId);
    void updateUserInfo(Long userId, User user);
    void updatePassword(Long userId, String oldPassword, String newPassword);
}
