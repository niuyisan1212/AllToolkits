package com.hhqq.ats.entity.fastEnter;

import lombok.Data;

import java.io.Serializable;

/**
 * 站口信息表
 */
@Data
public class Entrance implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     *  唯一主键id
     */
    private String id;

    /**
     *  关联车站id
     */
    private String stationId;

    /**
     *  站口名称
     */
    private String entranceName;

    /**
     *  最近进站口
     */
    private int nearestPlatform;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getStationId() {
        return stationId;
    }

    public void setStationId(String stationId) {
        this.stationId = stationId;
    }

    public String getEntranceName() {
        return entranceName;
    }

    public void setEntranceName(String entranceName) {
        this.entranceName = entranceName;
    }

    public int getNearestPlatform() {
        return nearestPlatform;
    }

    public void setNearestPlatform(int nearestPlatform) {
        this.nearestPlatform = nearestPlatform;
    }
}
