package com.wwx.service;

import com.wwx.dto.WordQueryDto;
import com.wwx.entity.UserWord;
import com.wwx.vo.ResultTotalAndWord;

public interface WordService {
    ResultTotalAndWord find(WordQueryDto wqd);

    void updateStatus(UserWord uw);

    void delete(Integer wordId, Integer userId);

}
