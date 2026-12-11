package com.wwx.mapper;

import com.wwx.entity.TestItem;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface TestItemMapper {
    void iserntTestItems(List<TestItem> testItems);

    List<TestItem> selectTestItems(Integer testId);

    Integer updateItemUserAns(Integer option, Integer testItemId);

    Integer delete(Integer testId);
}
