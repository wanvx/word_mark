package com.wwx.service;

import com.wwx.entity.User;

public interface UserService {

    User checkUser(String username, String password);

    User findUserById(Integer userId);

    void register(User user);
}
