package com.wwx.controller;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.wwx.common.Result;
import com.wwx.dto.CreateTestDto;
import com.wwx.entity.Test;
import com.wwx.entity.TestItem;
import com.wwx.exception.DataValidationException;
import com.wwx.service.TestService;
import com.wwx.vo.TestInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.zip.DataFormatException;

@Slf4j
@RestController
@RequestMapping("/test")
public class TestController {
    @Autowired
    private TestService testService;

    //创建考试
    @PostMapping("/createTest")
    public Result createTest(@RequestBody CreateTestDto ctd, @RequestAttribute("userId")Integer userId){

        ctd.setUserId(userId);
        Integer enSize = ctd.getEnSize();
        Integer cnSize = ctd.getCnSize();
        if(enSize == null || cnSize == null || enSize < 0 || cnSize < 0 || enSize + cnSize != 0)
            throw new DataValidationException("输入的题数大小不合法");
        if(ctd.getBookIds() == null || ctd.getBookIds().isEmpty())
            throw new DataValidationException("请至少选择一本书来出题");


        TestInfo testInfo = testService.createTest(ctd);
        return Result.success(testInfo);
    }

    //提交答案
    @PutMapping("/submitAnswer")
    public Result submitAnswer(Integer option, Integer testItemId, Integer testId,
                               @RequestAttribute("userId")Integer userId){

        if(option == null || option > 3 || option < 0 || testItemId == null) throw new RuntimeException("传入参数异常");
        testService.updateTestItem(option, testItemId, testId, userId);
        return Result.success();
    }

    //结束考试
    @PutMapping("/finishTest")
    public Result finishTest(Integer testId, @RequestAttribute("userId")Integer userId){
        if(testId == null) throw new DataValidationException("考试编号不能为空");
        Double score = testService.finishTest(testId, userId);
        return Result.success(score);
    }

    //查询全部考试
    @GetMapping("/findAllTest")
    public Result findAllTest(@RequestAttribute("userId")Integer userId){
        List<Test> allTest = testService.findAllTest(userId);
        return Result.success(allTest);
    }

    //单独查询一场考试的全部信息
    @GetMapping("/{testId}")
    public Result getTestById(@PathVariable("testId")Integer testId,@RequestAttribute("userId")Integer userId){
        if(testId == null) throw new DataValidationException("考试编号不能为空");
        TestInfo testInfo = testService.getTestById(testId, userId);
        return Result.success(testInfo);
    }

    //删除考试
    @DeleteMapping
    public Result delete(Integer testId, @RequestAttribute("userId")Integer userId){
        if(testId == null) throw new DataValidationException("考试编号不能为空");
        testService.delete(testId, userId);
        return Result.success();
    }
}
