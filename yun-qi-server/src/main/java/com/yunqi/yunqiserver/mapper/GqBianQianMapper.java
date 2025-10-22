package com.yunqi.yunqiserver.mapper;

import com.yunqi.yunqiserver.domain.GqBianQian;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface GqBianQianMapper {
    @Select("select * from bq_gq where user_id = ${account}")
    List<GqBianQian> queryAllGqBianqianById(int account);
    @Select("select * from bq_gq where id = ${id}")
    GqBianQian queryGqBianqianById(int id);
    @Insert("insert into bq_gq (user_id,text,title,is_public,img1) values (#{userId},#{text},#{title},#{isPublic},#{imageName})")
    int postGqbqByUserId(int userId, String text, String title,boolean isPublic,String imageName);

    @Update("UPDATE bq_gq SET title = #{title}, text = #{text} ,is_public=#{is_public} WHERE id = #{id}")
    int updateGqbqByUserId(@Param("id") int id, @Param("text") String text, @Param("title") String title, @Param("is_public")boolean is_public);
    @Delete("DELETE from bq_gq WHERE id = #{id}")
    int deleteGqbqByUserId(int id);
}
