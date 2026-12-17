package com.wfhsecurity.entity;

import java.time.LocalDateTime;

/**
 * 映射待处理提醒任务表 {@code Wfh_Security_Job_Log}。
 */
public class JobLog {

    private String jobId;
    private String openId;
    private String openName;
    /**
     * false 表示尚未发送微信提醒；true 表示已提醒、待后续短信处理。
     */
    private Boolean sendFlag;
    /**
     * 创建任务时保存的用户提醒配置快照（JSON）。
     */
    private String userConfig;
    private String extInfo;
    /**
     * 创建时间由数据库默认值生成。
     */
    private LocalDateTime gmtCreateTime;
    /**
     * 更新时间由数据库自动维护。
     */
    private LocalDateTime gmtUpdateTime;
    /**
     * 该提醒任务计划执行的时间。
     */
    private LocalDateTime executeTime;

    public String getJobId() {
        return jobId;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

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

    public Boolean getSendFlag() {
        return sendFlag;
    }

    public void setSendFlag(Boolean sendFlag) {
        this.sendFlag = sendFlag;
    }

    public String getUserConfig() {
        return userConfig;
    }

    public void setUserConfig(String userConfig) {
        this.userConfig = userConfig;
    }

    public String getExtInfo() {
        return extInfo;
    }

    public void setExtInfo(String extInfo) {
        this.extInfo = extInfo;
    }

    public LocalDateTime getGmtCreateTime() {
        return gmtCreateTime;
    }

    public void setGmtCreateTime(LocalDateTime gmtCreateTime) {
        this.gmtCreateTime = gmtCreateTime;
    }

    public LocalDateTime getGmtUpdateTime() {
        return gmtUpdateTime;
    }

    public void setGmtUpdateTime(LocalDateTime gmtUpdateTime) {
        this.gmtUpdateTime = gmtUpdateTime;
    }

    public LocalDateTime getExecuteTime() {
        return executeTime;
    }

    public void setExecuteTime(LocalDateTime executeTime) {
        this.executeTime = executeTime;
    }
}
