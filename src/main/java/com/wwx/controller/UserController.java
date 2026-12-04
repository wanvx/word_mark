package com.wwx.controller;

import com.wwx.common.JwtUtils;
import com.wwx.common.Result;
import com.wwx.entity.User;
import com.wwx.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;

@Slf4j
@RestController
public class UserController {
    @Autowired
    private JwtUtils jwtUtils;
    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public Result login(String username, String password){

        if(username==null||password==null||username.isEmpty()||password.isEmpty())
            return Result.error("账号或者密码为空");

        User user = userService.findUser(username, password, null);

        if(user != null){
            HashMap<String, Object> map = new HashMap<>();
            map.put("username", user.getUsername());
            map.put("userId", user.getUserId());
            String token = jwtUtils.buildToken(map);
            return Result.success(token);
        }
        return Result.error("账号或者密码错误");
    }

    @GetMapping("/user")
    public Result findUserById(@RequestAttribute("userId") Integer userId){
        User user = userService.findUser(null, null, userId);
        return Result.success(user);
    }
}
