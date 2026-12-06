package com.wwx.service;

import com.wwx.dto.WordQueryDto;
import com.wwx.entity.UserWord;
import com.wwx.entity.Word;
import com.wwx.vo.ResultTotalAndWord;

import java.util.List;

public interface WordService {
    ResultTotalAndWord find(WordQueryDto wqd);

    void updateStatus(UserWord uw);

    void delete(Integer wordId, Integer userId);

    Integer onlyReturnCount(WordQueryDto wqd);

}
