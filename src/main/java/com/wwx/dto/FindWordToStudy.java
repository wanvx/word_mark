package com.wwx.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

//用于封装控制层对于“背单词功能”的请求
public class FindWordToStudy {
    private Integer size;
    private Integer userId;
    private Integer bookId;
}
