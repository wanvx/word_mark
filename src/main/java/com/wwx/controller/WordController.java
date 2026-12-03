package com.wwx.controller;

import com.wwx.common.Result;
import com.wwx.dto.WordQueryDto;
import com.wwx.entity.Word;
import com.wwx.service.WordService;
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
        List<Word> list = wordService.find(wqd);
        return Result.success(list);
    }

}
