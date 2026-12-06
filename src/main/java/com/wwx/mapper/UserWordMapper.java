package com.wwx.mapper;

import com.wwx.entity.UserWord;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserWordMapper {
    Integer updateStatus(UserWord uw);

    void insert(UserWord uw);

    Integer delete(Integer wordId, Integer userId);

    UserWord find(Integer wordId, Integer userId);
}
