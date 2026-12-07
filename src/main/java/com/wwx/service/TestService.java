package com.wwx.service;

import com.wwx.dto.CreateTestDto;
import com.wwx.entity.TestItem;

import java.util.List;

public interface TestService {
    List<TestItem> createTest(CreateTestDto ctd);

    void updateTestItem(Integer option, Integer testItemId, Integer testId, Integer userId);
}
