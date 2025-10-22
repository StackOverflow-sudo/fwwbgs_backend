package com.yunqi.yunqiserver.controller;

import com.yunqi.yunqiserver.Util.Base64Util;
import com.yunqi.yunqiserver.domain.Activity;
import com.yunqi.yunqiserver.mapper.ActivityMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.Base64;
import java.util.List;

import static com.yunqi.yunqiserver.statics.StaticProp.IMAGE_PATH;

@RestController
@RequestMapping("/activity")
public class ActivityController {
    @Autowired
    ActivityMapper activityMapper;
    //发布活动
    //停止活动
    //请求所有活动列表
    @GetMapping("/all")
    public List<Activity> getAllActivity(){
        System.out.println(activityMapper.getAllActivity());
        return activityMapper.getAllActivity();
    }
    @PostMapping("/post")
    public int postActivity(String title,int duration,String image) throws IOException {
        String img;
        img = Base64Util.saveBase64Image(image,IMAGE_PATH);
        return activityMapper.insertActivity(title,duration,img);
    }
    @PostMapping("delete")
    public int deleteActivityById(int id){
        return activityMapper.deleteActivityById(id);
    }
}
