package com.wwx.service;

import com.wwx.dto.WordQueryDto;
import com.wwx.entity.Word;

import java.util.List;

public interface WordService {
    public List<Word> find(WordQueryDto wqd);
}
