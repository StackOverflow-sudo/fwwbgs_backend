package com.yunqi.yunqiserver.controller;

import com.yunqi.yunqiserver.domain.JqNotice;
import com.yunqi.yunqiserver.service.AttractionNoticeService;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/attract_notice")
public class AttractionNoticeController {
    @Autowired
    AttractionNoticeService attractionNoticeService;
    /*
    * 获取
    * */
    //返回时间最近的3个通知
    @GetMapping("/list")
    @ResponseBody
    public List<JqNotice> queryThreeLatestNotice(@Param("jq_id")int jq_id){
        return attractionNoticeService.queryThreeLatestNotice(jq_id);
    }
    //获取通知详情，根据通知id
    @GetMapping("/pick")
    @ResponseBody
    public JqNotice queryLatestNoticeById(@Param("id")int id){
        return attractionNoticeService.queryLatestNoticeById(id);
    }
    /*
    * 上传
    * */
    //上传某一景区通知，根据景区id
}
