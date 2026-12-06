package com.wwx.service.impl;

import com.wwx.dto.FindWordToStudy;
import com.wwx.entity.UserWord;
import com.wwx.mapper.UserWordMapper;
import com.wwx.mapper.WordMapper;
import com.wwx.vo.ResultTotalAndWord;
import com.wwx.vo.ResultWord;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Random;

import static java.lang.Math.min;

@Slf4j
@Service
public class StudyServiceImpl implements com.wwx.service.StudyService {
    @Autowired
    private WordMapper wordMapper;
    @Autowired
    private UserWordMapper userWordMapper;

    //背单词功能的业务层
    @Override
    public ResultTotalAndWord findWordTostudy(FindWordToStudy fwts) {
        List<ResultWord> all = wordMapper.findWordToStudy(fwts);

        //如果发现all为空说明已经背完，直接返回
        if( all == null || all.isEmpty() ) return new ResultTotalAndWord(0, all);

        //all不为空
        Integer size = min(all.size(), fwts.getSize()); //如果词库的词不足，不会返回预定数量的词
        Random rdm = new Random();
        for(int i = 0 ; i < size ; i++){
            int j = rdm.nextInt(all.size());
            Collections.swap(all, i, j);
        }
        return new ResultTotalAndWord(size, all.subList(0, size));
    }

    @Override
    public UserWord handleResult(Integer wordId, Integer status, Integer userId) {
        UserWord userWord = userWordMapper.find(wordId, userId);
        if(userWord != null){
            log.info("表中有对应关系，直接更新");
            //选择不记得，那么状态修改成2不记得，仍需要背次数重置为2，并且忘记次数+1
            if(status == 2){
                userWord.setForgetCnt(userWord.getForgetCnt()+1);
                userWord.setStatus(2);
                userWord.setRemainTimes(2);
                //System.out.println(userWord);
            }else if(status == 0){
            //选择记得
                if(userWord.getStatus() == 2 && userWord.getRemainTimes() == 2){
                    //若是当前状态为2且仍然需要背次数为2，那么背次数-1
                    userWord.setRemainTimes(userWord.getRemainTimes()-1);
                }else{
                    //其他状态直接设为记得
                    userWord.setRemainTimes(0);
                    userWord.setStatus(0);
                }
            }else{
                userWord.setStatus(1);
                userWord.setRemainTimes(1);
            }
            userWordMapper.updateStatus(userWord);
            return userWord;
        }else{
            //表中没有对应关系
            log.info("未找到该条关系,根据当前选择插入数据");
            Integer forgetCnt = Integer.valueOf( status != 2 ? 0 : 1);
            UserWord uw = new UserWord(userId, wordId, status, forgetCnt, status);
            userWordMapper.insert(uw);
            return uw;
        }

    }

}
