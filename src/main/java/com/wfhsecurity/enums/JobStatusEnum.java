package com.wfhsecurity.enums;

/**
 * 任务状态枚举类
 */
public enum JobStatusEnum {

    USER_SIGN_IN_SUCCESS(1, "用户签到成功"),

    SEND_MESSAGE_SUCCESS(2, "发送消息成功"),

    SEND_MESSAGE_FAIL(3, "发送消息失败"),

    ARCHIVE_SUCCESS(4, "归档成功");

    /**
     * 状态码
     */
    private Integer statusCode;

    /**
     * 状态描述
     */
    private String statusDesc;

    JobStatusEnum (Integer statusCode, String statusDesc) {
        this.statusCode = statusCode;
        this.statusDesc = statusDesc;
    }

    public Integer getStatusCode() {
        return statusCode;
    }

    public String getStatusDesc() {
        return statusDesc;
    }

    public static JobStatusEnum getByStatusCode(Integer statusCode) {
        for (JobStatusEnum jobStatusEnum : JobStatusEnum.values()) {
            if (jobStatusEnum.getStatusCode().equals(statusCode)) {
                return jobStatusEnum;
            }
        }
        return null;
    }
}
