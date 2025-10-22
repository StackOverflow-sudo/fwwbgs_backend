package com.yunqi.yunqiserver.mapper;

import com.yunqi.yunqiserver.domain.GkBianQian;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Mapper
@ResponseBody
public interface BianqianGuangChangMapper {
    @Select("select * from bq_gq where is_public = 1")
    List<GkBianQian> queryAllGqPublicBianQian();
    @Select("select * from bq_wl where is_public = 1")
    List<GkBianQian> queryAllWlPublicBianQian();
    @Update("UPDATE bq_gq SET `like` = `like` + 1 WHERE id = #{id}")
    void updatePublicBianQianById(int id);
    @Update("UPDATE bq_wl SET `like` = `like` + 1 WHERE id = #{id}")
    void updatePublicBianQianById2(int id);
    @Insert("Insert into likes Values(#{id},#{userId})")
    void insertLikesTable(int id, int userId);
    @Select("select * from likes where id = #{id} and user_id =#{userId}")
    GkBianQian queryLikeTable(int id, int userId);
    @Select("select * from bq_gq where is_public = 1 and user_id=#{userId}")
    List<GkBianQian> queryGqPublicBianQianById(int userId);
    @Select("select * from bq_wl where is_public = 1 and user_id=#{userId}")
    List<GkBianQian> queryWlPublicBianQianById(int userId);
}
