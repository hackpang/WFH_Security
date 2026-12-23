package com.wfhsecurity.entity;

import java.time.LocalDateTime;

/**
 * 映射已处理提醒任务归档表 {@code Wfh_Security_Job_Log_Archive}。
 */
public class JobLogArchive {

    private String jobId;
    private String openId;
    private String openName;
    /**
     * false 表示尚未发送微信提醒；true 表示已提醒、待后续短信处理。
     */
    private Boolean sendFlag;
    /**
     * 归档的用户提醒配置快照（JSON），数据库要求非空。
     */
    private String userConfig;
    /**
     * 处理结果
     * @see com.wfhsecurity.enums.JobStatusEnum
     */
    private Integer jobStatus;

    /**
     * 扩展信息
     */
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

    public Integer getJobStatus() {
        return jobStatus;
    }

    public void setJobStatus(Integer jobStatus) {
        this.jobStatus = jobStatus;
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
