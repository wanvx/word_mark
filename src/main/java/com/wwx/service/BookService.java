package com.wwx.service;

import com.wwx.entity.Book;

import java.util.List;

public interface BookService {
    public List<Book> findAll();
    public void update(Integer userId, Integer bookId);
}
