package com.musichub.service;

import com.musichub.dao.UserDao;
import com.musichub.entity.User;
import com.musichub.util.MD5Util;

public class UserService {
    private UserDao userDao = new UserDao();

    public boolean register(String username, String password, String email) {
        if (userDao.getByUsername(username) != null) {
            return false;
        }
        User user = new User();
        String salt = MD5Util.generateSalt();
        user.setUsername(username);
        user.setPassword(MD5Util.md5(password, salt));
        user.setSalt(salt);
        user.setEmail(email);
        return userDao.register(user);
    }

    public User login(String username, String password) {
        return userDao.login(username, password);
    }

    public User getByUsername(String username) {
        return userDao.getByUsername(username);
    }
}