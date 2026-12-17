package com.wfhsecurity.entity;

import java.time.LocalDateTime;

/**
 * 映射小程序反馈表 {@code Wfh_Security_Feedback}。
 */
public class Feedback {

    private String feedbackId;
    private String openId;
    private String openName;
    private String feedBackMsg;
    /**
     * 处理状态：1 表示已解决，0 表示未解决。
     */
    private Integer feedbackStatus;
    /**
     * 对话方向：1 表示用户反馈，2 表示开发者回复。
     */
    private Integer feedbackFlow;
    private String extInfo;
    /**
     * 创建时间由数据库默认值生成。
     */
    private LocalDateTime gmtCreateTime;
    /**
     * 更新时间由数据库自动维护。
     */
    private LocalDateTime gmtUpdateTime;

    public String getFeedbackId() {
        return feedbackId;
    }

    public void setFeedbackId(String feedbackId) {
        this.feedbackId = feedbackId;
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

    public String getFeedBackMsg() {
        return feedBackMsg;
    }

    public void setFeedBackMsg(String feedBackMsg) {
        this.feedBackMsg = feedBackMsg;
    }

    public Integer getFeedbackStatus() {
        return feedbackStatus;
    }

    public void setFeedbackStatus(Integer feedbackStatus) {
        this.feedbackStatus = feedbackStatus;
    }

    public Integer getFeedbackFlow() {
        return feedbackFlow;
    }

    public void setFeedbackFlow(Integer feedbackFlow) {
        this.feedbackFlow = feedbackFlow;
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
}
