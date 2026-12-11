package com.wwx.mapper;

import com.wwx.entity.Test;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface TestMapper {

    void insertTest(Test test);

    Test select(Integer testId);

    void updateScore(Integer testId, Double score);

    List<Test> findAllTest(Integer userId);

    void delete(Integer testId);
}
