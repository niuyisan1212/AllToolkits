package com.hhqq.ats.controller.fastEntry;


import com.hhqq.ats.entity.fastEnter.Station;
import com.hhqq.ats.service.fastEntry.StationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/fastEntry/station")
public class StationController {

    @Autowired
    private StationService stationService;

    @GetMapping("/stationList")
    @ResponseBody
    public List<Station> list()
    {
        return stationService.selectList();
    }
}
