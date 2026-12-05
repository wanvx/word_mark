package com.wwx.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
//可以用于响应“查询”和“背单词”的单词
public class ResultWord {
    private Integer wordId;
    private String word;
    private String chinese;
    private Integer bookId;
    private Integer status; //2不记得 1模糊 0记得
    private Integer forgetCnt;//忘记的次数
    private Integer remainTimes;//剩余的次数
}
