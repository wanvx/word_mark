package com.wwx.service.impl;

import com.wwx.common.Interceptor;
import com.wwx.dto.CreateTestDto;
import com.wwx.entity.Word;
import com.wwx.mapper.WordMapper;
import com.wwx.service.TestService;
import com.wwx.service.WordService;
import com.wwx.vo.TestProblem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

@Service
public class TestServiceImpl implements TestService {
    @Autowired
    private WordMapper wordMapper;

    @Override
    public List<TestProblem> createTest(CreateTestDto ctd) {
        Integer enSize = ctd.getEnSize();
        Integer cnSize = ctd.getCnSize();
        Integer totalSize = enSize + cnSize;
        //获取已学过的单词和全部单词
        //已学过的单词列表负责组成题目和答案，全部单词列表补充选项
        List<Word> list = wordMapper.findWordToCreateTest(ctd.getUserId(), ctd.getBookIds(), 2);
        List<Word> all = wordMapper.findAll();

        Random rdm = new Random();
        for(int i = 0 ; i < totalSize ; i++){
            int j =rdm.nextInt(0, list.size()) ;
            Collections.swap(list, i , j);
        }

        List<TestProblem> res = new ArrayList<>(totalSize);
        for(int i = 0 ; i < totalSize ; i++){
            TestProblem tp = new TestProblem();
            if(i < enSize){

                res.set(i, tp);
            }else{

            }
        }
        return res;
    }
}
