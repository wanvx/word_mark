package com.wwx.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
//用于封装控制层对于“查看单词”的查询条件
public class WordQueryDto {
    private String keyword;
    private Integer sortBy; //0默认顺序 1按Id 2按单词字母
    private Integer sortOrder;//0默认正序 1倒序
    private List<Integer> bookIds;
    private Integer userId;
    private Integer status;// 2不记得 1模糊 0记得 -1未学 null全部
    private Integer startNum;
    private Integer startPage;
    private Integer pageSize;
}
