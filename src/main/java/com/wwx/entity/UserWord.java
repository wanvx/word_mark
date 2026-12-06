package com.wwx.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserWord {
    private Integer userId;
    private Integer wordId;
    private Integer status;
    private Integer forgetCnt;
    private Integer remainTimes;
}
