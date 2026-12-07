package com.wwx.controller;

import com.wwx.common.Result;
import com.wwx.dto.CreateTestDto;
import com.wwx.entity.TestItem;
import com.wwx.service.TestService;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RestController
@RequestMapping("/test")
public class TestController {
    @Autowired
    private TestService testService;

    @PostMapping
    public Result createTest(@RequestBody CreateTestDto ctd, @RequestAttribute("userId")Integer userId){
        ctd.setUserId(userId);

        Integer enSize = ctd.getEnSize();
        Integer cnSize = ctd.getCnSize();
        if(enSize == null || cnSize == null || enSize < 0 || cnSize < 0){
            throw new RuntimeException("输入的题数大小不合法");
        }

        List<TestItem> items = testService.createTest(ctd);
        return Result.success(items);
    }

    @PutMapping
    public Result submitAnswer(Integer option, Integer testItemId, Integer testId,
                               @RequestAttribute("userId")Integer userId){

        if(option == null || option > 3 || option < 0 || testItemId == null) throw new RuntimeException("传入参数异常");
        testService.updateTestItem(option, testItemId, testId, userId);
        return Result.success();
    }
}
