package com.hhqq.ats.controller.fastEntry;

import com.hhqq.ats.entity.fastEnter.Platform;
import com.hhqq.ats.service.fastEntry.EntranceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/fastEntry/entrance")
public class EntranceController {

    @Autowired
    private EntranceService entranceService;

    @GetMapping("/getNearestPlatform")
    public String getNearestPlatform(String stationId, String platformNumber)
    {
        if(StringUtils.isEmpty(platformNumber)){
            return "参数传递异常，请选择站台号";
        }
        int jzkNumber = Integer.parseInt(platformNumber);
        return entranceService.getNearestPlatformByEntrance(stationId, jzkNumber);
    }

    @GetMapping("/platformList")
    public List<Platform> getPlatformList(String stationId)
    {
        return entranceService.listByStationId(stationId);
    }

}
