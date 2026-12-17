package com.wfhsecurity.dto;

/**
 * 小程序用户反馈数据传输对象，不包含 GMT 创建和更新时间。
 */
public class FeedbackDto {

    private String feedbackId;
    private String openId;
    private String openName;
    private String feedBackMsg;
    private Integer feedbackStatus;
    private Integer feedbackFlow;
    private String extInfo;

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
}
