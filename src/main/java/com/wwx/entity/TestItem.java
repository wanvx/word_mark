package com.wwx.entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class TestItem {
    private Integer testItemId;
    private Integer testId;
    private String problem;
    private List<String> options = new ArrayList<>();
    private Integer rightAns;
    private Integer userAns;

    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;

    public void change(){
        if (options != null && optionA != null && optionB != null && optionC != null && optionD != null) {
            options.clear();
            options.addAll(List.of(optionA, optionB, optionC, optionD));
        }
    }
}
