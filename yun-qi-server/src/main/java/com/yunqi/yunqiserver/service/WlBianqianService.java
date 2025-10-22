package com.yunqi.yunqiserver.service;

import com.yunqi.yunqiserver.domain.GqBianQian;
import com.yunqi.yunqiserver.domain.WlBianQian;
import com.yunqi.yunqiserver.mapper.GqBianQianMapper;
import com.yunqi.yunqiserver.mapper.WlBianQianMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class WlBianqianService {
    @Autowired
    WlBianQianMapper wlBianQianMapper;
    /*
     * 查找
     */
    public List<WlBianQian> queryAllWlBianqianById(int account) {
        return wlBianQianMapper.queryAllWlBianqianById(account);
    }

    public WlBianQian queryWlBianqianById(int id) {
        return wlBianQianMapper.queryWlBianqianById(id);
    }
}
