package com.wfhsecurity.dto;

import lombok.Data;

import java.util.List;

/**
 * 用户配置dto
 */
@Data
public class UserConfigDto {
    /**
     * 每周几触发
     */
    private List<Integer> weeks;

    /**
     * 哪几个小时触发
     */
    private List<Integer> hours;

    /**
     * 紧急联系人手机号
     */
    private String emergencyContactPhone;

    /**
     * 重要联系人手机号，同事或者伴侣
     */
    private String importantHelperPhone;
}
