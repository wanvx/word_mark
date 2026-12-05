package com.wwx.controller;

import com.wwx.common.Result;
import com.wwx.dto.FindWordToStudy;
import com.wwx.dto.WordQueryDto;
import com.wwx.dto.WordStatusUpdate;
import com.wwx.service.WordService;
import com.wwx.vo.ResultTotalAndWord;
import com.wwx.vo.ResultWord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/word")
public class WordController {
    @Autowired
    private WordService wordService;

    //接收“背单词功能”的参数，并返回单词
    @PostMapping("/findWordToStudy")
    public Result needWordToStudy(@RequestBody FindWordToStudy fwts,
                                  @RequestAttribute("userId") Integer userId){
        fwts.setUserId(userId);
        return Result.success(wordService.findWordTostudy(fwts));
    }

    //接收“查询单词”的条件并返回单词
    @PostMapping("/query")
    public Result find(@RequestBody WordQueryDto wqd,
                       @RequestAttribute("userId") Integer userId){
        wqd.setUserId(userId);
        return Result.success(wordService.find(wqd));
    }

    //更新单词状态
    @PutMapping
    public Result updateStatus(@RequestBody WordStatusUpdate wsu,
                               @RequestAttribute("userId") Integer userId){
        wsu.setUserId(userId);
        wordService.updateStatus(wsu);
        return Result.success();
    }

    //如果更新状态是重置为未学，那么直接删除关联表中的数据
    @DeleteMapping
    public Result delete (Integer wordId,
                          @RequestAttribute("userId") Integer userId){
        wordService.delete(wordId, userId);
        return Result.success();
    }
}
