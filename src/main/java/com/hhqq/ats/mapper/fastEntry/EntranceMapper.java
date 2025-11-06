package com.hhqq.ats.mapper.fastEntry;

import com.hhqq.ats.entity.fastEnter.Entrance;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface EntranceMapper {
    /**
     * 查找 所有的车站信息
     * @return
     */
    public List<Entrance> selectList(String stationId);
}
