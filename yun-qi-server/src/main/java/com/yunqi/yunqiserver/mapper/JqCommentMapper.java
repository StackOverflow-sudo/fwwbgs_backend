package com.yunqi.yunqiserver.mapper;

import com.yunqi.yunqiserver.domain.JqComment;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface JqCommentMapper {
    @Select("select * from jq_comment where jq_id = #{jqId} ORDER BY time DESC")
    List<JqComment> queryAllQjCommentByJqId(int jqId);
    @Insert("INSERT INTO jq_comment (user_id,jq_id, text) VALUES (#{user_id},#{jqId}, #{text})")
    int insertQjCommentByJqId(int user_id,int jqId, String text);
}
