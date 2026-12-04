package com.wwx.controller;

import com.wwx.common.Result;
import com.wwx.dto.WordQueryDto;
import com.wwx.dto.WordStatusUpdate;
import com.wwx.entity.Word;
import com.wwx.service.WordService;
import com.wwx.vo.ResultTotalAndWord;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Update;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/word")
public class WordController {
    @Autowired
    private WordService wordService;

    @PostMapping
    public Result find(@RequestBody WordQueryDto wqd,
                       @RequestAttribute("userId") Integer userId){
        wqd.setUserId(userId);
        ResultTotalAndWord resultTotalAndWord = wordService.find(wqd);
        return Result.success(resultTotalAndWord);
    }

    @PutMapping
    public Result updateStatus(@RequestBody WordStatusUpdate wsu,
                               @RequestAttribute("userId") Integer userId){
        wsu.setUserId(userId);
        wordService.updateStatus(wsu);
        return Result.success();
    }

    @DeleteMapping
    public Result delete (Integer wordId,
                          @RequestAttribute("userId") Integer userId){
        wordService.delete(wordId, userId);
        return Result.success();
    }
}
