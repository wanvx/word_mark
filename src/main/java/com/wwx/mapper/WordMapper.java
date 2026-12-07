package com.wwx.mapper;

import com.wwx.dto.FindWordToStudy;
import com.wwx.dto.WordQueryDto;
import com.wwx.entity.Word;
import com.wwx.vo.ResultWord;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface WordMapper {
    //用于查询单词模块
    List<ResultWord> find(WordQueryDto wqd);
    Integer findTotal(WordQueryDto wqd);

    //用于背单词模块
    List<ResultWord> findWordToStudy(FindWordToStudy fwts);

    //用于考试模块
    List<Word> findWordToCreateTest(Integer userId, List<Integer> bookIds, Integer status);

    List<Word> findAll(List<Integer> bookIds);
}
