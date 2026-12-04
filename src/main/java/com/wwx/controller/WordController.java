package com.wwx.controller;

import com.wwx.common.Result;
import com.wwx.dto.WordQueryDto;
import com.wwx.entity.Word;
import com.wwx.service.WordService;
import com.wwx.vo.ResultTotalAndWord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/word")
public class WordController {
    @Autowired
    private WordService wordService;

    @PostMapping
    public Result find(@RequestBody WordQueryDto wqd){
        ResultTotalAndWord resultTotalAndWord = wordService.find(wqd);
        return Result.success(resultTotalAndWord);
    }

}
