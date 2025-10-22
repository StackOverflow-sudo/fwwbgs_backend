package com.yunqi.yunqiserver.mapper;

import com.yunqi.yunqiserver.domain.Activity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
@Mapper
public interface ActivityMapper {
    @Select("select * from activity")
    List<Activity> getAllActivity();
    @Insert("insert into activity (title,duration,img) values (#{title},#{duration},#{img})")
    int insertActivity(String title , int duration,String img);
    @Delete("delete from activity where id=#{id}")
    int deleteActivityById(int id);
}
