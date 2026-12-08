package com.wwx.vo;

import com.wwx.entity.Test;
import com.wwx.entity.TestItem;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TestInfo {
    private Test test;
    private List<TestItem> testItems;
}
