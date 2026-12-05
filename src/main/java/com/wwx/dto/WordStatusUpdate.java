package com.wwx.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
//用于封装“修改单词状态”的相关参数
public class WordStatusUpdate {
    private Integer userId;
    private Integer wordId;
    private Integer status;//2不记得 1模糊 0记得 null未学
    private Integer remainTimes;
}
