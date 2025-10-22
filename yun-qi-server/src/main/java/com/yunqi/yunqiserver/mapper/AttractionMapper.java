package com.yunqi.yunqiserver.mapper;

import com.yunqi.yunqiserver.domain.Jq;
import com.yunqi.yunqiserver.domain.Store;
import com.yunqi.yunqiserver.domain.User;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface AttractionMapper {
    //    @Select("select * from custom_user where account = #{id}")
//    public User queryUserById(@Param("id") int id);
    @Select("select * from jqtj where region = #{region}")
    public List<Jq> queryAllAttractionByRegion(@Param("region") String region);
    @Select("select * from jqtj where id = #{id}")
    public Jq queryAttractionById(@Param("id") int id);
    @Select("select DISTINCT region from jqtj")
    List<String> queryAllCity();
    @Update("update jqtj set name=#{name} ,text=#{text} where id = #{id}")
    int updateAttractionById(int id, String name, String text);
    @Update("update jqtj set img1=#{img1} ,text=#{text} where id = #{id}")
    int updateimg1(String img1 ,int id);
    @Update("update jqtj set img2=#{img2} ,text=#{text} where id = #{id}")
    int updateimg2(String img2, int id);
    @Update("update jqtj set img3=#{img3} ,text=#{text} where id = #{id}")
    int updateimg3(String img3,int id);
    @Select("select * from store where jq_id=#{id} ORDER BY price DESC")
    List<Store> queryStoreById(int id);
    @Update("update store set name=#{name},price=#{price} where id=#{id}")
    int updateStoreById(int id, String name, float price);
    @Insert("insert into store (name,price,jq_id) values (#{name},#{price},#{jq_id})")
    int insertStoreById(String name, float price,int jq_id);
}
