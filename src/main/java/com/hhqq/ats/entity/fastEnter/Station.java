package com.hhqq.ats.entity.fastEnter;

import lombok.Data;

import java.io.Serializable;

/**
 * 车站信息表
 */
@Data
public class Station implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     *  唯一主键id
     */
    private String id;

    /**
     *  车站名称
     */
    private String stationName;

    /**
     * 优先级（值越低，客流量越大）
     */
    private String grade;
}
