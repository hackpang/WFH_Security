package com.wfhsecurity.dto;

import java.time.LocalDateTime;

/**
 * 微信用户数据传输对象，不包含 GMT 创建和更新时间。
 */
public class WechatUserDto {

    private String openId;
    private String openName;
    private String userConfig;
    private Integer userStatus;
    private LocalDateTime jobLastUpdateTime;
    private String extInfo;

    public String getOpenId() {
        return openId;
    }

    public void setOpenId(String openId) {
        this.openId = openId;
    }

    public String getOpenName() {
        return openName;
    }

    public void setOpenName(String openName) {
        this.openName = openName;
    }

    public String getUserConfig() {
        return userConfig;
    }

    public void setUserConfig(String userConfig) {
        this.userConfig = userConfig;
    }

    public Integer getUserStatus() {
        return userStatus;
    }

    public void setUserStatus(Integer userStatus) {
        this.userStatus = userStatus;
    }

    public LocalDateTime getJobLastUpdateTime() {
        return jobLastUpdateTime;
    }

    public void setJobLastUpdateTime(LocalDateTime jobLastUpdateTime) {
        this.jobLastUpdateTime = jobLastUpdateTime;
    }

    public String getExtInfo() {
        return extInfo;
    }

    public void setExtInfo(String extInfo) {
        this.extInfo = extInfo;
    }
}
