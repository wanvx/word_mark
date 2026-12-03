package com.wwx.service.impl;

import com.wwx.entity.Book;
import com.wwx.mapper.BookMapper;
import com.wwx.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookMapper bookMapper;

    @Override
    public List<Book> findAll(){
        return bookMapper.findAll();
    }

    @Override
    public void update(Integer userId, Integer bookId) {
        bookMapper.update(userId, bookId);
    }
}
