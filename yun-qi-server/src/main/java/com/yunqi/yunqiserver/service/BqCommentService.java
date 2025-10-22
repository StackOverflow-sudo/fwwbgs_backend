package com.yunqi.yunqiserver.service;

import com.yunqi.yunqiserver.domain.BqComment;
import com.yunqi.yunqiserver.mapper.BqCommentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class BqCommentService {
    @Autowired
    BqCommentMapper bqCommentMapper;
    public List<BqComment> queryAllBqById(int bqId) {
        return bqCommentMapper.queryAllBqById(bqId);
    }
    public List<BqComment> queryAllBq(){
        return bqCommentMapper.queryAllBq();
    }
    public int commentById(int bqId, int userId, String text) {
        if(bqCommentMapper.commentById(bqId,userId,text)>0)
            return 0;
        else
            return 1;
    }

    public int deleteByid(int id){
        if(bqCommentMapper.deleteById(id)>0)
            return 0;
        else
            return 1;
    }

    public List<BqComment> selectDep() {
        return bqCommentMapper.selectDep("**");
    }
}
