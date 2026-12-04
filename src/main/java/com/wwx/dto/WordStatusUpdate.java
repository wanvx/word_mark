package com.wwx.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WordStatusUpdate {
    private Integer userId;
    private Integer wordId;
    private Integer status;
}
