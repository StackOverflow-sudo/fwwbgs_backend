package com.yunqi.yunqiserver.controller;

import com.yunqi.yunqiserver.domain.BqComment;
import com.yunqi.yunqiserver.domain.User;
import com.yunqi.yunqiserver.service.BqCommentService;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/bq_comment")
public class BqCommentController {
    @Autowired
    BqCommentService bqCommentService;
    @GetMapping("/ab_all")
    public List<BqComment> queryAllBq(){
        return bqCommentService.queryAllBq();
    }
    @GetMapping("/all")
    public List<BqComment> queryAllBqById(@Param("bq_id")int bq_id){
        return bqCommentService.queryAllBqById(bq_id);
    }

    @PostMapping("/comment")
    public int commentById(HttpServletRequest request, @RequestParam("text") String text, @RequestParam("bq_id")int bq_id,  @RequestParam("user_id")int user_id){
        String filteredText = (String) request.getAttribute("filteredText");
        System.out.println(text);
        System.out.println("过滤后"+filteredText);
        return bqCommentService.commentById(bq_id,user_id,filteredText);
    }
    @PostMapping("/ab_del")
    public int deleteById(int id){
        return bqCommentService.deleteByid(id);
    }
    @GetMapping("/ab_dep")
    public List<BqComment> selectDep(){
        System.out.println("ss");
        return bqCommentService.selectDep();
    }
}
