package com.wwx.controller;

import com.wwx.common.Result;
import com.wwx.dto.CreateTestDto;
import com.wwx.entity.TestItem;
import com.wwx.service.TestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/test")
public class TestController {
    @Autowired
    private TestService testService;

    @PostMapping
    public Result createTest(@RequestBody CreateTestDto ctd, @RequestAttribute("userId")Integer userId){
        ctd.setUserId(userId);
        List<TestItem> items = testService.createTest(ctd);
        return Result.success(items);
    }
}
