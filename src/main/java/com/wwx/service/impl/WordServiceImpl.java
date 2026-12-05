package com.wwx.service.impl;

import com.wwx.dto.FindWordToStudy;
import com.wwx.dto.WordQueryDto;
import com.wwx.dto.WordStatusUpdate;
import com.wwx.mapper.UserWordMapper;
import com.wwx.mapper.WordMapper;
import com.wwx.service.WordService;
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
public class WordServiceImpl implements WordService {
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

    //返回分页查询的结果
    @Override
    public ResultTotalAndWord find(WordQueryDto wqd) {
        if(wqd.getPageSize() == null || wqd.getPageSize() == 0) wqd.setPageSize(10);
        if(wqd.getStartNum() == null || wqd.getStartNum() == 0) wqd.setStartNum(1);
        wqd.setStartPage( ( wqd.getStartNum() - 1 ) * wqd.getPageSize() );

        List<ResultWord> list = wordMapper.find(wqd);
        Integer total = wordMapper.findTotal(wqd);
        return new ResultTotalAndWord(total, list);
    }

    //在查询页面修改数据成记得、模糊、不记得三个状态
    @Override
    public void updateStatus(WordStatusUpdate wsu) {
        Integer cnt = userWordMapper.updateStatus(wsu);
        if(cnt == null || cnt == 0){
            log.info("该条数据不存在");
            userWordMapper.insert(wsu);
        }else{
            log.info("不用插入新数据,原数据以符合要求");
        }
    }

    //在查询页面修改成未学状态
    @Override
    public void delete(Integer wordId, Integer userId) {
        Integer delete = userWordMapper.delete(wordId, userId);
        log.info("成功删除"+delete+"条数据");
    }

}
