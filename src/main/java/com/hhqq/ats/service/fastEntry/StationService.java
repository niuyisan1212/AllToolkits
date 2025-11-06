package com.hhqq.ats.service.fastEntry;

import com.hhqq.ats.entity.fastEnter.Station;
import com.hhqq.ats.mapper.fastEntry.StationMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StationService {

    @Autowired
    private StationMapper stationMapper;
    public List<Station> selectList()
    {
        return stationMapper.selectList();
    }
}
