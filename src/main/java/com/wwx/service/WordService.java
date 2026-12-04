package com.wwx.service;

import com.wwx.dto.WordQueryDto;
import com.wwx.dto.WordStatusUpdate;
import com.wwx.entity.Word;
import com.wwx.vo.ResultTotalAndWord;

import java.util.List;

public interface WordService {
    public ResultTotalAndWord find(WordQueryDto wqd);

    void updateStatus(WordStatusUpdate wsu);

    void delete(Integer wordId, Integer userId);
}
