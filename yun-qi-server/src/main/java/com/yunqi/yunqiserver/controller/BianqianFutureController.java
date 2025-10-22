package com.yunqi.yunqiserver.controller;

import com.yunqi.yunqiserver.domain.GqBianQian;
import com.yunqi.yunqiserver.domain.WlBianQian;
import com.yunqi.yunqiserver.service.WlBianqianService;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/bq_future")
public class BianqianFutureController {
    @Autowired
    WlBianqianService wlBianqianService;

    /*
    * 查询
    * */
    //获取某个用户的获取全部便签，根据用户account
    @GetMapping("/all")
    @ResponseBody
    public List<WlBianQian> queryAllGqBianqianById(@Param("account")int account){
        return wlBianqianService.queryAllWlBianqianById(account);
    }
    //获取某个便签的内容，根据用户id和某一便签id
    @GetMapping("/pick")
    @ResponseBody
    public WlBianQian queryGqBianqianById(@Param("id")int id){
        return wlBianqianService.queryWlBianqianById(id);
    }
    /*
    * 更新
    * */
    //更新便签的内容，根据用户id和某一便签id
    //删除便签，根据用户名和某一便签id
}
