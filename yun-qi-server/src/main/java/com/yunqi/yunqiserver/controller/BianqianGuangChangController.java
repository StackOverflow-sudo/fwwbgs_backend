package com.yunqi.yunqiserver.controller;

import com.yunqi.yunqiserver.domain.GkBianQian;
import com.yunqi.yunqiserver.domain.GqBianQian;
import com.yunqi.yunqiserver.domain.WlBianQian;
import com.yunqi.yunqiserver.service.BianqianGuangChangService;
import com.yunqi.yunqiserver.service.GqBianqianService;
import com.yunqi.yunqiserver.service.UserService;
import com.yunqi.yunqiserver.service.WlBianqianService;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.sql.Timestamp;
import java.util.List;
@RestController
@RequestMapping("/bqgc")
public class BianqianGuangChangController {
    @Autowired
    BianqianGuangChangService bianqianGuangChangService;
    @Autowired
    private GqBianqianService gqBianqianService;

    @Autowired
    private WlBianqianService wlBianqianService;

    @GetMapping("/recommend")
    @ResponseBody
    public List<GkBianQian> queryAllBQianSortBylike(){
        System.out.println("搜索全部便签");
        return bianqianGuangChangService.queryAllBQianSortBylike();
    }

    @GetMapping("travel")
    @ResponseBody
    public List<GkBianQian> queryAllTravelBq(){
        return bianqianGuangChangService.queryAllTravelBQianSortBylike();
    }
    @GetMapping("play")
    @ResponseBody
    public List<GkBianQian> queryAllPlayBq() {
        return bianqianGuangChangService.queryAllPlayBQianSortBylike();
    }
    @GetMapping("gq")
    @ResponseBody
    public List<GkBianQian> queryAllGqBq(){
        return bianqianGuangChangService.queryAllGqBQianSortBylike();
    }
    @GetMapping("wl")
    @ResponseBody
    public List<GkBianQian> queryAllWlBq(){
        return bianqianGuangChangService.queryAllWlBQianSortBylike();
    }
    @GetMapping("self")
    @ResponseBody
    public List<GkBianQian> queryAllSelfBq(@Param("user_id")int user_id){
        return bianqianGuangChangService.queryAllSelfBQianSortBylike(user_id);
    }

    @GetMapping("like")
    public int updateLikeplusOne(@Param("id")int id,@Param("user_id")int user_id){
        if(!bianqianGuangChangService.queryikeTable(id,user_id)){
            return 1;
        }else{
            bianqianGuangChangService.updateLikeplusOne(id,user_id);
            return 0;
        }
    }
    @GetMapping("query_like")
    public int queryLikeOne(@Param("id")int id,@Param("user_id")int user_id){
        if(!bianqianGuangChangService.queryikeTable(id,user_id)){
            return 1;
        }else{
            return 0;
        }
    }
    @GetMapping("pick")
    public GkBianQian queryBqById(@Param("id")int id){

        GqBianQian gqBianQian = gqBianqianService.queryGqBianqianById(id);
        WlBianQian wlBianQian = wlBianqianService.queryWlBianqianById(id);
        GkBianQian gkBianQian;
        if(gqBianQian != null)
        gkBianQian = new GkBianQian(
                gqBianQian.getTime(),
                gqBianQian.getText(),
                gqBianQian.getId(),
                gqBianQian.getUser_id(),
                gqBianQian.getImg1(),
                gqBianQian.getImg2(),
                gqBianQian.getIs_public(),
                gqBianQian.getLike(),
                gqBianQian.getTitle()
        );
        else
            gkBianQian = new GkBianQian(
                    wlBianQian.getTime(),
                    wlBianQian.getText(),
                    wlBianQian.getId(),
                    wlBianQian.getUser_id(),
                    wlBianQian.getImg1(),
                    wlBianQian.getImg2(),
                    wlBianQian.getIs_public(),
                    wlBianQian.getLike(),
                    wlBianQian.getTitle()
            );
        return gkBianQian;
    }

    @GetMapping("/ct_all")
    public List<GkBianQian> queryAll(){
        return bianqianGuangChangService.queryAllBQianSortBylike();
    }
    @GetMapping("/ct_all2")
    public List<GkBianQian> queryAll2(){
        return bianqianGuangChangService.queryKySortBylike();
    }
}
