package com.yunqi.yunqiserver.mapper;

import com.yunqi.yunqiserver.domain.JqNotice;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface AttractionNoticeMapper {
    @Select("select * from jq_notice where jq_id = #{jqId}")
    List<JqNotice> queryAllNotice(int jqId);

    @Select("select * from jq_notice where id = #{id}")
    JqNotice queryLatestNoticeById(int id);
}
