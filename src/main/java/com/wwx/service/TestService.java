package com.wwx.service;

import com.wwx.dto.CreateTestDto;
import com.wwx.entity.Test;
import com.wwx.entity.TestItem;
import com.wwx.vo.TestInfo;

import java.util.List;

public interface TestService {
    TestInfo createTest(CreateTestDto ctd);

    void updateTestItem(Integer option, Integer testItemId, Integer testId, Integer userId);

    Double finishTest(Integer testId, Integer userId);

    List<Test> findAllTest(Integer userId);

    TestInfo getTestById(Integer testId, Integer userId);

    void delete(Integer testId, Integer userId);
}
