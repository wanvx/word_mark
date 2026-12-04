package com.wwx.service.impl;

import com.wwx.dto.WordQueryDto;
import com.wwx.dto.WordStatusUpdate;
import com.wwx.entity.Word;
import com.wwx.mapper.UserWordMapper;
import com.wwx.mapper.WordMapper;
import com.wwx.service.WordService;
import com.wwx.vo.ResultTotalAndWord;
import com.wwx.vo.ResultWord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WordServiceImpl implements WordService {
    @Autowired
    private WordMapper wordMapper;
    @Autowired
    private UserWordMapper userWordMapper;

    @Override
    public ResultTotalAndWord find(WordQueryDto wqd) {
        if(wqd.getPageSize() == null || wqd.getPageSize() == 0) wqd.setPageSize(10);
        if(wqd.getStartNum() == null || wqd.getStartNum() == 0) wqd.setStartNum(1);
        wqd.setStartPage( ( wqd.getStartNum() - 1 ) * wqd.getPageSize() );

        List<ResultWord> list = wordMapper.find(wqd);
        Integer total = wordMapper.findTotal(wqd);
        return new ResultTotalAndWord(total, list);
    }

    @Override
    public void updateStatus(WordStatusUpdate wsu) {
        Integer cnt = userWordMapper.updateStatus(wsu);
        if(cnt == null || cnt == 0){
            userWordMapper.insert(wsu);
        }
    }
}
