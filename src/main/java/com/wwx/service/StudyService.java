package com.wwx.service;

import com.wwx.dto.FindWordToStudy;
import com.wwx.entity.UserWord;
import com.wwx.vo.ResultTotalAndWord;

public interface StudyService {
    ResultTotalAndWord findWordTostudy(FindWordToStudy fwts);
    UserWord handleResult(Integer wordId, Integer status, Integer useId);
}
