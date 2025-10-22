package com.yunqi.yunqiserver.mapper;

import com.yunqi.yunqiserver.domain.GqBianQian;
import com.yunqi.yunqiserver.domain.WlBianQian;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
@Mapper
public interface WlBianQianMapper {
    @Select("select * from bq_wl where user_id = ${account}")
    List<WlBianQian> queryAllWlBianqianById(int account);
    @Select("select * from bq_wl where id = ${id}")
    WlBianQian queryWlBianqianById(int id);
}
