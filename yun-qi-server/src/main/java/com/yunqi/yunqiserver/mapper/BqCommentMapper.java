package com.yunqi.yunqiserver.mapper;

import com.yunqi.yunqiserver.domain.BqComment;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface BqCommentMapper {
    @Select("SELECT * FROM bq_comment WHERE bq_id = #{bqId} ORDER BY time DESC")
    List<BqComment> queryAllBqById(int bqId);

    @Insert("insert into bq_comment (bq_id, user_id, text) VALUES (#{bqId}, #{userId}, #{text})")
    int commentById(int bqId, int userId, String text);
    @Select("SELECT * FROM bq_comment ORDER BY time DESC")
    List<BqComment> queryAllBq();
    @Delete("Delete from bq_comment where id = #{id}")
    int deleteById(int id);
    @Select("SELECT * FROM bq_comment WHERE text LIKE concat('%',#{value,jdbcType=VARCHAR},'%')")
    List<BqComment> selectDep(String value);
}
