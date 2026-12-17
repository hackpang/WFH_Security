package com.wfhsecurity.enums;

/**
 * 通用返回码枚举
 */
public enum ReturnCodeEnum {

    SUCCESS(200, "成功"),

    FAIL(300, "失败");
    /**
     * 返回码
     */
    private Integer code;

    /**
     * 返回码描述
     */
    private String desc;

    ReturnCodeEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public Integer getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    public static ReturnCodeEnum getByCode(Integer code) {
        for (ReturnCodeEnum returnCodeEnum : ReturnCodeEnum.values()) {
            if (returnCodeEnum.getCode().equals(code)) {
                return returnCodeEnum;
            }
        }
        return null;
    }
}
