package com.wwx.mapper;

import com.wwx.entity.Test;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface TestMapper {
    void insertTest(Test test);
}
