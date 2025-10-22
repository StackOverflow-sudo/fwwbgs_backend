package com.yunqi.yunqiserver.service;

import com.yunqi.yunqiserver.domain.JqComment;
import com.yunqi.yunqiserver.mapper.JqCommentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JqCommentService {
    @Autowired
    private JqCommentMapper jqCommentMapper;

    public List<JqComment> queryAllQjCommentByJqId(int jqId) {
        return jqCommentMapper.queryAllQjCommentByJqId(jqId);
    }

    public int insertQjCommentByJqId(int user_id,int jqId, String text) {
        return jqCommentMapper.insertQjCommentByJqId(user_id,jqId, text);
    }
}
