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
    public User checkUser(String username, String password) {
        User user = userMapper.findUser(username, password,null);
        if(user != null) user.setPassword(null);
        return user;
    }

    @Override
    public User findUserById(Integer userId) {
        User user = userMapper.findUser(null, null, userId);
        if(user != null) user.setPassword(null);
        return user;
    }

    @Override
    public void register(User user) {
        User other = userMapper.findUser(user.getUsername(), null, null);
        if(other != null) throw new RuntimeException("已经存在该账号用户");
        userMapper.insert(user);
    }

}
