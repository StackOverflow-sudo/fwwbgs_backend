package com.yunqi.yunqiserver.service;

import com.yunqi.yunqiserver.Util.Base64Util;
import com.yunqi.yunqiserver.domain.GqBianQian;
import com.yunqi.yunqiserver.mapper.GqBianQianMapper;
import com.yunqi.yunqiserver.statics.StaticProp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

import static com.yunqi.yunqiserver.statics.StaticProp.IMAGE_PATH;

@Service
public class GqBianqianService {

    @Autowired
    GqBianQianMapper gqBianQianMapper;
    /*
     * 查找
     */
    public List<GqBianQian> queryAllGqBianqianById(int account) {
        return gqBianQianMapper.queryAllGqBianqianById(account);
    }

    public GqBianQian queryGqBianqianById(int id) {
        return gqBianQianMapper.queryGqBianqianById(id);
    }

    public int postGqbqByUserId(int userId, String text, String title, boolean isPublic,String image,String imageName) throws IOException {
        System.out.println(image);
        if(image != null) {
            imageName = Base64Util.saveBase64Image(image, IMAGE_PATH);
            return gqBianQianMapper.postGqbqByUserId(userId, text, title, isPublic,imageName);
        }else return gqBianQianMapper.postGqbqByUserId(userId, text, title, isPublic,null);
    }

    public int updateGqbqByUserId(int id, String text, String title, boolean is_public, String image,String imageName) {
        return gqBianQianMapper.updateGqbqByUserId(id,text,title,is_public);
    }

    public int deletGqbqByUserId(int id) {
        return gqBianQianMapper.deleteGqbqByUserId(id);
    }

    /*
    * 插入
    * */
}
