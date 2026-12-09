package com.wwx.mapper;

import com.wwx.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper {
    public User findUser(String username, String password, Integer userId);

    void insert(User user);
}
