package com.wwx.service.impl;

import com.wwx.dto.CreateTestDto;
import com.wwx.dto.WordQueryDto;
import com.wwx.entity.Test;
import com.wwx.entity.TestItem;
import com.wwx.entity.Word;
import com.wwx.exception.NeedRollBackException;
import com.wwx.mapper.TestItemMapper;
import com.wwx.mapper.TestMapper;
import com.wwx.mapper.WordMapper;
import com.wwx.service.TestService;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.javassist.expr.NewExpr;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Slf4j
@Service
public class TestServiceImpl implements TestService {
    @Autowired
    private WordMapper wordMapper;
    @Autowired
    private TestMapper testMapper;
    @Autowired
    private TestItemMapper testItemMapper;

    @Override
    @Transactional(rollbackFor = {Exception.class})
    public List<TestItem> createTest(CreateTestDto ctd) {
        Integer enSize = ctd.getEnSize();
        Integer cnSize = ctd.getCnSize();
        int totalSize = enSize + cnSize;

        //先查询单词数量是否够用来出题
        WordQueryDto wqd = new WordQueryDto();
        wqd.setUserId(ctd.getUserId());
        wqd.setBookIds(ctd.getBookIds());
        wqd.setStatus(0);
        if(totalSize > wordMapper.findTotal(wqd)){
            throw new RuntimeException("已学单词不足够出题");
        }

        //获取已学过的单词和全部单词
        //已学过的单词列表负责组成题目和答案，全部单词列表补充选项
        List<Word> list = wordMapper.findWordToCreateTest(ctd.getUserId(), ctd.getBookIds(), 0);
        List<Word> all = wordMapper.findAll(ctd.getBookIds());

        //先挑选出totalSize条word作为出题蓝本(前totalSize条数据)
        Random rdm = new Random();
        for(int i = 0 ; i < totalSize ; i++){
            int j =rdm.nextInt(i, list.size()) ;
            Collections.swap(list, i , j);
        }

        List<TestItem> res = new ArrayList<>(totalSize);
        Collections.shuffle(all);
        int p=0;
        for(int i = 0 ; i < totalSize ; i++){

            TestItem item = new TestItem();
            String problem;
            List<String> options = new ArrayList<>(4);

            //先创建英语题目，再创建中文题目
            if(i < enSize){
                //题目
                problem = list.get(i).getWord();
                //选项
                options.add(list.get(i).getChinese());
                for(int j = 1 ; j < 4 ; j++, p++){
                    while(true){
                        if(p>=all.size()){
                            p=0;
                            Collections.shuffle(all);
                        }
                        if(!options.get(0).equals(all.get(p).getChinese())) break;
                        p++;
                    }
                    options.add(all.get(p).getChinese());
                }

            }else{
                //题目
                problem = list.get(i).getChinese();
                //选项
                options.add(list.get(i).getWord());
                for(int j = 1 ; j < 4 ; j++, p++){
                    while(true){
                        if(p>=all.size()){
                            p=0;
                            Collections.shuffle(all);
                        }
                        if(!options.get(0).equals(all.get(p).getWord())) break;
                        p++;
                    }
                    options.add(all.get(p).getWord());
                }

            }

            //打乱正确选项，并且保存正确答案位置用于记录在数据库中
            int idx = rdm.nextInt(0, 4);
            Collections.swap(options, 0, idx);
            item.setProblem(problem);
            item.setOptions(options);
            item.setRightAns(idx);

            res.add(item);
        }
        Collections.shuffle(res);

        //准备在这里插入数据库
        //1.准备考试信息
        LocalDateTime start = LocalDateTime.now();
        Integer duration = ctd.getDuration();
        if(duration == null || duration <= 0) throw new RuntimeException("考试时间设置不合理");
        LocalDateTime deadline = start.plusMinutes(duration);
        String testName = ctd.getTestName();
        if(testName == null || testName.isEmpty()) testName = start.format(DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm"))+"开始的考试";
        Test test = new Test(null, ctd.getUserId(), start, deadline, duration, null, totalSize, testName, 0);
        //2.插入考试信息，并且返回testId
        testMapper.insertTest(test);
        Integer testId = test.getTestId();
        //3.插入单条考试数据
        res.forEach(item -> item.setTestId(testId));
        testItemMapper.iserntTestItems(res);


        res.forEach(item->item.setRightAns(null));
        return res;
    }

    @Override
    public void updateTestItem(Integer option, Integer testItemId, Integer testId, Integer userId) {
        Test test = testMapper.select(testId);
        if(!Objects.equals(test.getUserId(), userId)) throw new RuntimeException("不能更改其他用户的答案");
        if(test.getStatus() == 1 || test.getDeadline().isBefore(LocalDateTime.now())) {
            if(test.getScore() == null){
                log.info("考试成绩为空，需要计算分数");
                updateScore(testId);
            }
            throw new RuntimeException("考试已经结束");
        }
        Integer i = testItemMapper.updateItemUserAns(option, testItemId);
        if(i == null || i != 1){
            throw new RuntimeException("答案修改失败，可能是传入题号与考试号不符合");
        }
    }

    public void updateScore(Integer testId){
        List<TestItem> testItems = testItemMapper.selectTestItems(testId);
        double right = 0.0, error = 0.0;
        for(TestItem item : testItems){
            //如果用户答案和答案不符或者为空，那么判错
            if(Objects.equals(item.getUserAns(), item.getRightAns())) right++;
            else error++;
        }
        double score = 100.0 * right / (right + error) ;
        testMapper.updateScore(testId, score);
        log.info("已更新考试分数为"+score);
    };
}
