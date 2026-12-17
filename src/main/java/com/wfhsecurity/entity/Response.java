package com.wfhsecurity.entity;

/**
 * 通用返回对象
 */

public class Response<T> {

    /**
     * 通用返回码枚举
     * @see com.wfhsecurity.enums.ReturnCodeEnum
     */
    private Integer code;

    /**
     * 返回信息
     */
    private String message;

    /**
     * 返回的数据
     */
    private T data;

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
