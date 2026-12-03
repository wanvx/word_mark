package com.wwx.service;

import com.wwx.entity.User;

public interface UserService {
    public User findUser(String username, String password, Integer userId);
}
