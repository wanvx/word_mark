package com.wwx.controller;

import com.wwx.common.Result;
import com.wwx.dto.WordQueryDto;
import com.wwx.entity.UserWord;
import com.wwx.service.WordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/word")
public class WordController {
    @Autowired
    private WordService wordService;

    //接收“查询单词”的条件并返回单词
    @PostMapping("/queryWord")
    public Result find(@RequestBody WordQueryDto wqd,
                       @RequestAttribute("userId") Integer userId){
        wqd.setUserId(userId);
        return Result.success(wordService.find(wqd));
    }

    //更新单词状态
    @PutMapping
    public Result updateStatus(@RequestBody UserWord uw,
                               @RequestAttribute("userId") Integer userId){
        uw.setUserId(userId);
        uw.setRemainTimes(uw.getStatus());
        wordService.updateStatus(uw);
        return Result.success();
    }

    //如果更新状态是重置为未学，那么直接删除关联表中的数据
    @DeleteMapping
    public Result delete (Integer wordId,
                          @RequestAttribute("userId") Integer userId){
        wordService.delete(wordId, userId);
        return Result.success();
    }

    //只返回符合条件单词的数量
    @PostMapping("/queryCount")
    public Result onlyReturnCount(@RequestBody WordQueryDto wqd, @RequestAttribute("userId") Integer userId){
        wqd.setUserId(userId);
        return Result.success(wordService.onlyReturnCount(wqd));
    }
}
