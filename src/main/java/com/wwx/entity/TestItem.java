package com.wwx.entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class TestItem {
    private Integer testItemId;
    private Integer testId;
    private String problem;
    private List<String> options;
    private Integer rightAns;
    private Integer userAns;
}
