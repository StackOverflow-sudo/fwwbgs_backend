package com.yunqi.yunqiserver.service;

import com.yunqi.yunqiserver.domain.JqNotice;
import com.yunqi.yunqiserver.mapper.AttractionNoticeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

@Service
public class AttractionNoticeService {
    @Autowired
    AttractionNoticeMapper attractionNoticeMapper;
    public List<JqNotice> queryThreeLatestNotice(int jqId) {
        List<JqNotice> notice = attractionNoticeMapper.queryAllNotice(jqId);
        notice.sort(Comparator.comparing(JqNotice::getTime).reversed());
        List<JqNotice> latestNotices = notice.subList(0, Math.min(3, notice.size()));
        return latestNotices;
    }

    public JqNotice queryLatestNoticeById(int id) {
        return attractionNoticeMapper.queryLatestNoticeById(id);
    }
}
