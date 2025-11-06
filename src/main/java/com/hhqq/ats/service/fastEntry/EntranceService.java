package com.hhqq.ats.service.fastEntry;

import com.hhqq.ats.entity.fastEnter.Entrance;
import com.hhqq.ats.entity.fastEnter.Platform;
import com.hhqq.ats.mapper.fastEntry.EntranceMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;

@Service
public class EntranceService {

    @Autowired
    private EntranceMapper entranceMapper;

    /**
     * 根据进站口 查询最近的入站口
     * @param stationId 车站Id
     * @param platformNumber  车票上显示的进站口
     * @return
     */
    public String getNearestPlatformByEntrance(String stationId, int platformNumber) {
        List<Entrance> entranceList = entranceMapper.selectList(stationId);
        Entrance finalEntrance = null;
        if(!CollectionUtils.isEmpty(entranceList)) {
            finalEntrance = entranceList.get(0);
            for (int i = 1; i < entranceList.size(); i++) {
                int lastDiff = Math.abs((finalEntrance.getNearestPlatform() - platformNumber));
                int curDiff = Math.abs((entranceList.get(i).getNearestPlatform() - platformNumber));
                if (curDiff < lastDiff) {
                    finalEntrance = entranceList.get(i);
                }
            }
        }
        return finalEntrance == null ? "很抱歉，数据库中没有查询到相关信息！" : finalEntrance.getEntranceName();
    }

    /**
     * 根据车站Id 查找当前车站所有的站台信息
     * @param stationId 车站Id
     * @return
     */
    public List<Platform> listByStationId(String stationId) {
        List<Entrance> entranceList = entranceMapper.selectList(stationId);
        int maxPlatformNumber = -1;
        if(!CollectionUtils.isEmpty(entranceList)) {
            maxPlatformNumber = entranceList.get(0).getNearestPlatform();
            for (int i = 1; i < entranceList.size(); i++) {
                if (entranceList.get(i).getNearestPlatform() > maxPlatformNumber) {
                    maxPlatformNumber = entranceList.get(i).getNearestPlatform();
                }
            }
        }
        if(maxPlatformNumber == -1){
            return null;
        }
        List<Platform> platformList = new ArrayList<>();
        for(int i = 1; i <= maxPlatformNumber; i++){
            Platform platform = new Platform();
            platform.setPlatformNumber(i);
            platform.setPlatformName(String.valueOf(i) + "站台");
            platformList.add(platform);
        }
        return platformList;
    }
}
