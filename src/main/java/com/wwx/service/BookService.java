package com.wwx.service;

import com.wwx.entity.Book;

import java.util.List;

public interface BookService {
    List<Book> findAll();
    void update(Integer userId, Integer bookId);
}
