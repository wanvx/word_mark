package com.wwx.service.impl;

import com.wwx.dto.WordQueryDto;
import com.wwx.entity.Word;
import com.wwx.mapper.WordMapper;
import com.wwx.service.WordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WordServiceImpl implements WordService {
    @Autowired
    private WordMapper wordMapper;

    @Override
    public List<Word> find(WordQueryDto wqd) {
        return wordMapper.find(wqd);
    }
}
