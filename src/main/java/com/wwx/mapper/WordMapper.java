package com.wwx.mapper;

import com.wwx.dto.WordQueryDto;
import com.wwx.dto.WordStatusUpdate;
import com.wwx.entity.Word;
import com.wwx.vo.ResultWord;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface WordMapper {
    public List<ResultWord> find(WordQueryDto wqd);
    public Integer findTotal(WordQueryDto wqd);

    void updateStatus(WordStatusUpdate wsu);
}
