package com.wwx.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResultWord {
    private Integer wordId;
    private String word;
    private String chinese;
    private Integer bookId;
    private Integer status; //0不记得 1模糊 2记得
    private Integer forgetCnt;
}
