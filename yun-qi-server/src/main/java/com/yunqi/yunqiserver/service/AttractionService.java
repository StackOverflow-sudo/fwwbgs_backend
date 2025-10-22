package com.yunqi.yunqiserver.service;

import com.yunqi.yunqiserver.domain.Jq;
import com.yunqi.yunqiserver.domain.User;
import com.yunqi.yunqiserver.mapper.AttractionMapper;
import com.yunqi.yunqiserver.mapper.UserMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttractionService {
@Autowired
    private AttractionMapper attractionMapper;
    @Autowired
    public AttractionService(AttractionMapper attractionMapper) {
        this.attractionMapper = attractionMapper;
    }
    public List<Jq> queryAllAttractionByRegion(String region){
        return attractionMapper.queryAllAttractionByRegion(region);
    }
    public Jq queryAttractionById(int id) {
        return attractionMapper.queryAttractionById(id);
    }

    public List<String> queryAllCity() {
        return attractionMapper.queryAllCity();
    }

    public int updateAttractionById(int id,String name,String text) {
        return attractionMapper.updateAttractionById(id,name,text);
    }
}
