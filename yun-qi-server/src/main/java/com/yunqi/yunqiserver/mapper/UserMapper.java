package com.yunqi.yunqiserver.mapper;

import com.yunqi.yunqiserver.domain.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface UserMapper {
    @Select("select * from custom_user")
    public List<User> queryAllUser();
    @Select("select * from custom_user where account = #{id}")
    public User queryUserById(@Param("id") int id);
    @Update("UPDATE custom_user SET sign=#{sign} WHERE account=#{id}")
    int updateUser(@Param("id") int id, @Param("sign") String sign);
    @Select("SELECT COUNT(*) FROM custom_user WHERE account = #{account} AND password = #{password}")
    int login(@Param("account")int account,@Param("password")String password);
}
