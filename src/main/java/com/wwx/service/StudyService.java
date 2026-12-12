package com.wwx.service;

import com.wwx.dto.FindWordToStudy;
import com.wwx.entity.UserWord;
import com.wwx.entity.Word;

import java.util.List;

public interface StudyService {

    List<Word> findWordTostudy(FindWordToStudy fwts);

    UserWord handleResult(Integer wordId, Integer status, Integer useId);
}
