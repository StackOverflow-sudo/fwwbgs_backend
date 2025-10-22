package com.yunqi.yunqiserver.controller;

import com.yunqi.yunqiserver.domain.JqComment;
import com.yunqi.yunqiserver.service.JqCommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/jq_comment")
public class JqCommentController {

    @Autowired
    private JqCommentService jqCommentService;
    //根据景区id显示所有评论
    @GetMapping("/all")
    @ResponseBody
    public List<JqComment> queryAllQjCommentByJqId(@RequestParam("jq_id") int jq_id){
        return jqCommentService.queryAllQjCommentByJqId(jq_id);
    }
    //查看所有评论，以景区id分组

    //根据关键词查看所有评论
    /*
    *
    * 插入数据
    * */
    //发送评论
    @PostMapping("/post")
    public int insertQjCommentByJqId(HttpServletRequest request,@RequestParam("user_id")int user_id,@RequestParam("jq_id")int jq_id,@RequestParam("text")String text){
        String filteredText = (String) request.getAttribute("filteredText");
        System.out.println("过滤后"+filteredText);
        return jqCommentService.insertQjCommentByJqId(user_id,jq_id,filteredText);
    }
}
