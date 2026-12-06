package com.wwx.service;

import com.wwx.dto.CreateTestDto;
import com.wwx.vo.TestProblem;

import java.util.List;

public interface TestService {
    List<TestProblem> createTest(CreateTestDto ctd);
}
