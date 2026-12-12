package com.wwx.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
//可以用于响应“查询”的单词
public class ResultWord {
    private Integer wordId;
    private String word;
    private String chinese;
    //private Integer bookId;
    private Integer status; //2不记得 1模糊 0记得 -1未学
    private Integer forgetCnt;//忘记的次数
}
