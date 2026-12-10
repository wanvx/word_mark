package com.wwx.controller;

import com.wwx.common.Result;
import com.wwx.dto.FindWordToStudy;
import com.wwx.entity.UserWord;
import com.wwx.exception.DataValidationException;
import com.wwx.service.StudyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/study")
public class StudyController {

    @Autowired
    private StudyService studyService;

    //接收“背单词功能”的参数，并返回单词
    @PostMapping()
    public Result needWordToStudy(@RequestBody FindWordToStudy fwts,
                                  @RequestAttribute("userId") Integer userId){
        if(fwts.getSize() == null || fwts.getSize() < 0 || fwts.getSize() > 100)
            throw new DataValidationException("获取的数据大小不能为空也不能超出100的界限");
        if(fwts.getBookIds() == null || fwts.getBookIds().isEmpty())
            throw new DataValidationException("请至少选择一本书");

        fwts.setUserId(userId);
        return Result.success(studyService.findWordTostudy(fwts));
    }

    //接收每次背单词的返回结果
    @PutMapping
    public Result handleResult(Integer wordId, Integer status, @RequestAttribute("userId") Integer userId) {
        if (wordId == null || status == null || status < 0 || status > 2 ) throw new RuntimeException("数据不合法");
        UserWord uw = studyService.handleResult(wordId, status, userId);
        return Result.success(uw);
    }
}
