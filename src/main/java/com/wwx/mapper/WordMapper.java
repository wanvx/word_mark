package com.wwx.mapper;

import com.wwx.dto.WordQueryDto;
import com.wwx.entity.Word;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface WordMapper {
    public List<Word> find(WordQueryDto wqd);
}
