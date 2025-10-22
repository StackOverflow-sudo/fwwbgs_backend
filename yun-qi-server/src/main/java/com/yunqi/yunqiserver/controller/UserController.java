package com.yunqi.yunqiserver.controller;

import com.yunqi.yunqiserver.domain.User;
import com.yunqi.yunqiserver.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user0")
public class UserController {
    @Autowired
    UserService userService;
    /*
    * 查找
    * */
    //登录请求
    @PostMapping("/login")
    public User Login(@RequestBody User user){
        if(userService.login(user.getAccount(),user.getPassword())==0){
            User user2 = queryUserById(user.getAccount());
            return user2;
        }
        else return null;
    }
    @GetMapping("/all")
    @ResponseBody
    public List<User> queryAllUser() {
        return userService.queryAllUser();
    }
    @GetMapping("/pick")
    @ResponseBody
    public User queryUserById(@RequestParam("id") int id) {
        return userService.queryUserById(id);
    }
    /*
     * 更新
     * */
    //更新签名
    @PutMapping("/sign")
    @ResponseBody
    public int updateUserById(@RequestParam("id") int id, @RequestParam("sign") String sign) {
        if( userService.updateUserSignById(id, sign)>0){
            return 0;
        }else{
            return 1;
        }
    }
}
