package com.yunqi.yunqiserver.controller;

import com.yunqi.yunqiserver.domain.Jq;
import com.yunqi.yunqiserver.domain.Store;
import com.yunqi.yunqiserver.domain.User;
import com.yunqi.yunqiserver.mapper.AttractionMapper;
import com.yunqi.yunqiserver.service.AttractionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/attract")
public class AttractionController {
    @Autowired
    AttractionService attractionService;
    @Autowired
    AttractionMapper attractionMapper;
    //获取地区所有景区名称请求，根据地区
    /*
    * 查找
    * */
    @GetMapping("/all")
    @ResponseBody
    public List<Jq> queryAllAttractionByRegion(@RequestParam("region") String region) {
       return attractionService.queryAllAttractionByRegion(region);
    }
    @GetMapping("/pick")
    @ResponseBody
    public Jq queryUserById(@RequestParam("id") int id) {
        return attractionService.queryAttractionById(id);
    }
    //查找所有已注册的城市
    @GetMapping("/city")
    @ResponseBody
    public List<String> queryAllCity() {
        return attractionService.queryAllCity();
    }
    /*
     * 更新
     * */
    @PostMapping("/update")
    @ResponseBody
    public int updateAttractionById(int id,
                                         String name,
                                         String text) {
        return attractionService.updateAttractionById(id,name,text);
    }
    @PostMapping("/updateimg1")
    @ResponseBody
    private int updateimg1(String img1,int id){
        return attractionMapper.updateimg1(img1,id);
    }
    @PostMapping("/updateimg2")
    @ResponseBody
    private int updateimg2(String img2,int id){
        return attractionMapper.updateimg2(img2,id);
    }
    @PostMapping("/updateimg3")
    @ResponseBody
    private int updateimg3(String img3,int id){
        return attractionMapper.updateimg3(img3,id);
    }
    @GetMapping("/store")
    @ResponseBody List<Store> queryStoreById(int id){
        return attractionMapper.queryStoreById(id);
    }
    @PostMapping("/update_store")
    @ResponseBody int updateStoreById(int id,String name ,float price){
        return attractionMapper.updateStoreById(id , name ,price);
    }
    @PostMapping("/insert_store")
    @ResponseBody int insertStore(String name ,float price,int jq_id){
        return attractionMapper.insertStoreById(name ,price,jq_id);
    }
}
