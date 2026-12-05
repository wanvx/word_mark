package com.wwx.service;

import com.wwx.dto.FindWordToStudy;
import com.wwx.dto.WordQueryDto;
import com.wwx.dto.WordStatusUpdate;
import com.wwx.vo.ResultTotalAndWord;
import com.wwx.vo.ResultWord;

import java.util.List;

public interface WordService {
    ResultTotalAndWord find(WordQueryDto wqd);

    void updateStatus(WordStatusUpdate wsu);

    void delete(Integer wordId, Integer userId);

    ResultTotalAndWord findWordTostudy(FindWordToStudy fwts);
}
