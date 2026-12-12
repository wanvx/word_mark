package com.wwx.service.impl;

import com.wwx.dto.CreateTestDto;
import com.wwx.dto.WordQueryDto;
import com.wwx.entity.UserWord;
import com.wwx.entity.Word;
import com.wwx.mapper.UserWordMapper;
import com.wwx.mapper.WordMapper;
import com.wwx.service.WordService;
import com.wwx.vo.ResultTotalAndWord;
import com.wwx.vo.ResultWord;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.lang.Math.min;

@Slf4j
@Service
public class WordServiceImpl implements WordService {
    @Autowired
    private WordMapper wordMapper;
    @Autowired
    private UserWordMapper userWordMapper;

    //返回分页查询的结果
    @Override
    public ResultTotalAndWord find(WordQueryDto wqd) {
        if(wqd.getPageSize() == null || wqd.getPageSize() <= 0) wqd.setPageSize(10);
        if(wqd.getStartNum() == null || wqd.getStartNum() <= 0) wqd.setStartNum(1);
        wqd.setStartPage( ( wqd.getStartNum() - 1 ) * wqd.getPageSize() );

        List<ResultWord> list = wordMapper.find(wqd);
        Integer total = wordMapper.findTotal(wqd);
        return new ResultTotalAndWord(total, list);
    }

    //在查询页面修改数据成记得、模糊、不记得三个状态
    @Override
    public void updateStatus(UserWord uw) {
        //与if标签对应，防止更改次数
        uw.setForgetCnt(null);
        Integer cnt = userWordMapper.updateStatus(uw);
        if(cnt == null || cnt == 0){
            log.info("该条数据不存在");
            uw.setForgetCnt(0);
            userWordMapper.insert(uw);
        }else{
            log.info("不用插入新数据");
        }
    }

    //在查询页面修改成未学状态
    @Override
    public void delete(Integer wordId, Integer userId) {
        Integer delete = userWordMapper.delete(wordId, userId);
        log.info("成功删除"+delete+"条数据");
    }

    //只返回需要的单词的数量，可能用于各种地方的数据统计
    @Override
    public Integer onlyReturnCount(WordQueryDto wqd) {
        return wordMapper.findTotal(wqd);
    }

}
