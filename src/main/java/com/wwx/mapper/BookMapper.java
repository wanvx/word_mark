package com.wwx.mapper;

import com.wwx.entity.Book;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BookMapper {
    public List<Book> findAll();

    public void update(Integer userId, Integer bookId);
}
