package com.wwx.service.impl;

import com.wwx.entity.User;
import com.wwx.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements com.wwx.service.UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User findUser(String username, String password, Integer userId) {
        User user = userMapper.findUser(username, password, userId);
        if(user != null) user.setPassword(null);
        return user;
    }

}
