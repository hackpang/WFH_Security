package com.wfhsecurity.enums;

/**
 * 发送标志枚举
 */
public enum SendFlagEnum {
    SEND(Boolean.FALSE, "未发送"),

    NOT_SEND(Boolean.TRUE, "已发送");

    /**
     * 发送标志
     */
    private Boolean flag;

    /**
     * 发送标志描述
     */
    private String desc;

    SendFlagEnum(Boolean flag, String desc) {
        this.flag = flag;
        this.desc = desc;
    }

    public Boolean getFlag() {
        return flag;
    }

    public String getDesc() {
        return desc;
    }
}
