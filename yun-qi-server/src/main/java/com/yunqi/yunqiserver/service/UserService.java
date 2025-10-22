package com.yunqi.yunqiserver.service;

import com.yunqi.yunqiserver.domain.User;
import com.yunqi.yunqiserver.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Service
public class UserService {
    private UserMapper userMapper;
    @Autowired
    public UserService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }
    //返回某一用户信息
    public User queryUserById(int id){
        return userMapper.queryUserById(id);
    }
    //返回所有普通用户信息
    public List<User> queryAllUser(){
        return userMapper.queryAllUser();
    }
    //验证登录
    public int login(int account, String password){
        if (userMapper.login(account,password)>0){
            return 0;
        }else{
            return 1;
        }
    }
    //用户注册

    //更新签名
    public int updateUserSignById(int id, String sign){
        return userMapper.updateUser(id ,sign);
    }
}
