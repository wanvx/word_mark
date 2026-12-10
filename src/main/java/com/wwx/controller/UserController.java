package com.wwx.controller;

import com.wwx.common.JwtUtils;
import com.wwx.common.Result;
import com.wwx.entity.User;
import com.wwx.exception.DataValidationException;
import com.wwx.exception.LoginException;
import com.wwx.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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
            throw new LoginException("账号或者密码为空");

        User user = userService.checkUser(username, password);

        //数据库中未找到该用户
        if(user == null){
            throw new LoginException("账号或者密码错误");
        }

        HashMap<String, Object> map = new HashMap<>();
        map.put("username", user.getUsername());
        map.put("userId", user.getUserId());
        String token = jwtUtils.buildToken(map);
        return Result.success(token);
    }

    @PostMapping("/register")
    public Result register(@RequestBody User user){
        if(user.getUsername() == null || user.getPassword() == null || user.getUsername().isEmpty() || user.getPassword().isEmpty())
            throw new DataValidationException("输入的账号或者密码为空");
        if(user.getName() == null || user.getName().isEmpty())
            user.setName(user.getUsername());
        if(user.getUsername().length() > 18 && user.getPassword().length() > 48 && user.getName().length() > 18)
            throw new DataValidationException("输入的账号、密码、名字长度不能过长");
        userService.register(user);
        return Result.success();
    }

    //用于主页面查询用户信息
    @GetMapping("/user")
    public Result findUserById(@RequestAttribute("userId") Integer userId){
        User user = userService.findUserById(userId);
        return Result.success(user);
    }
}
