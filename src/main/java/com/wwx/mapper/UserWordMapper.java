package com.wwx.mapper;

import com.wwx.dto.WordStatusUpdate;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserWordMapper {
    public Integer updateStatus(WordStatusUpdate wsu);

    public void insert(WordStatusUpdate wsu);

    public Integer delete(Integer wordId, Integer userId);
}
