package com.wwx.controller;

import com.wwx.common.JwtUtils;
import com.wwx.common.Result;
import com.wwx.entity.User;
import com.wwx.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;

@Slf4j
@RestController
public class UserController {
    private JwtUtils jwtUtils = new JwtUtils();
    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public Result login(String username, String password){
        User user = userService.findUser(username, password);
        if(user != null){
            HashMap<String, Object> map = new HashMap<>();
            map.put("username", user.getUsername());
            map.put("password", user.getPassword());
            String token = jwtUtils.buildToken(map);
            return Result.success(token);
        }
        return Result.error("账号或者密码错误");
    }
}
