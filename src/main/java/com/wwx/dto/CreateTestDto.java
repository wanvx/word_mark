package com.wwx.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateTestDto {
    private String testName;
    private Integer userId;
    private Integer enSize;
    private Integer cnSize;
    private List<Integer> bookIds;
    private Integer duration;
}
