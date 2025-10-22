package com.yunqi.yunqiserver.controller;

import com.yunqi.yunqiserver.domain.GqBianQian;
import com.yunqi.yunqiserver.service.GqBianqianService;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/bq_past")
public class BianqianPastController {

    //删除便签，根据用户名和某一便签id
    @Autowired
    GqBianqianService gqBianqianService;

    /*
    * 查找
    * */
    //获取某个用户的全部便签，根据用户account
    @GetMapping("/all")
    @ResponseBody
    public List<GqBianQian> queryAllGqBianqianById(@Param("account") int account) {
        return gqBianqianService.queryAllGqBianqianById(account);
    }

    @GetMapping("/pick")
    @ResponseBody
    public GqBianQian queryGqBianqianById(@Param("id") int id) {
        return gqBianqianService.queryGqBianqianById(id);
    }
    //获取某个便签的内容，根据用户名和某一便签id
    /*
     * 插入
     * */
    @PostMapping("/send")
    public int postGqbqByUserId(HttpServletRequest request,@RequestParam("user_id")int user_id,@RequestParam("text")String text,@RequestParam("title")String title,@RequestParam("is_public")boolean is_public,@RequestParam("image")String image,@RequestParam("imageName")String imageName) throws IOException {
        String filteredText = (String) request.getAttribute("filteredText");
        return gqBianqianService.postGqbqByUserId(user_id,filteredText,title,is_public,image,imageName);
    }
    /*
    * 更新
    * */
    @PostMapping("/update")
    public int updateGqbqByUserId(HttpServletRequest request,@RequestParam("id")int id,@RequestParam("text")String text,@RequestParam("title")String title,@RequestParam("is_public")boolean is_public,@RequestParam("image")String image,@RequestParam("imageName")String imageName){
        String filteredText = (String) request.getAttribute("filteredText");
        return gqBianqianService.updateGqbqByUserId(id,filteredText,title,is_public,image,imageName);
    }
    /*
    * 删除
    * */
    @PostMapping("/delete")
    public int deleteGqbqByUserId(HttpServletRequest request,@RequestParam("id")int id){
        return gqBianqianService.deletGqbqByUserId(id);
    }
}
