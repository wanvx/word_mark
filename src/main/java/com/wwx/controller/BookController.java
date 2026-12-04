package com.wwx.controller;
import com.wwx.common.Result;
import com.wwx.entity.Book;
import com.wwx.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/book")
public class BookController {
    @Autowired
    private BookService bookService;

    @GetMapping
    public Result findAll(){
        List<Book> all = bookService.findAll();
        return Result.success(all);
    }

    @PutMapping
    public Result updateUserTarget(@RequestAttribute("userId") Integer userId,
                                   Integer bookId){

        bookService.update(userId, bookId);
        return Result.success();
    }
}
