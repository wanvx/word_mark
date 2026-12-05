package com.wwx.mapper;

import com.wwx.dto.FindWordToStudy;
import com.wwx.dto.WordStatusUpdate;
import com.wwx.vo.ResultWord;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserWordMapper {
    Integer updateStatus(WordStatusUpdate wsu);

    void insert(WordStatusUpdate wsu);

    Integer delete(Integer wordId, Integer userId);

}
