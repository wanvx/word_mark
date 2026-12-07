package com.wwx.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Test {
    private Integer testId;
    private Integer userId;
    private LocalDateTime start;
    private LocalDateTime deadline;
    private Integer duration;
    private Double score;
    private Integer size;
    private String testName;
    private Integer status; // 0未结束 1结束
}
