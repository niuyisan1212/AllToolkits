package com.hhqq.ats.entity.fastEnter;

import java.io.Serializable;

/**
 * 站台信息
 */
public class Platform implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     *  站台号
     */
    private int platformNumber;

    /**
     *  站台名称
     */
    private String platformName;

    public int getPlatformNumber() {
        return platformNumber;
    }

    public void setPlatformNumber(int platformNumber) {
        this.platformNumber = platformNumber;
    }

    public String getPlatformName() {
        return platformName;
    }

    public void setPlatformName(String platformName) {
        this.platformName = platformName;
    }
}
