package com.wfhsecurity.entity;

import java.time.LocalDateTime;

/**
 * 映射微信用户表 {@code Wfh_Security_Wechat_User}。
 */
public class WechatUser {

    private String openId;
    private String openName;
    /**
     * JSON 配置，例如启用的星期、提醒时段及联系人信息。
     */
    private String userConfig;
    /**
     * 用户状态：1 表示可用，0 表示不可用。
     */
    private Integer userStatus;
    /**
     * 最近一次生成提醒任务的时间；数据库字段允许为空。
     */
    private LocalDateTime jobLastUpdateTime;
    private String extInfo;
    /**
     * 创建时间由数据库默认值生成。
     */
    private LocalDateTime gmtCreatedTime;
    /**
     * 更新时间由数据库自动维护。
     */
    private LocalDateTime gmtUpdatedTime;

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

    public LocalDateTime getGmtCreatedTime() {
        return gmtCreatedTime;
    }

    public void setGmtCreatedTime(LocalDateTime gmtCreatedTime) {
        this.gmtCreatedTime = gmtCreatedTime;
    }

    public LocalDateTime getGmtUpdatedTime() {
        return gmtUpdatedTime;
    }

    public void setGmtUpdatedTime(LocalDateTime gmtUpdatedTime) {
        this.gmtUpdatedTime = gmtUpdatedTime;
    }
}
