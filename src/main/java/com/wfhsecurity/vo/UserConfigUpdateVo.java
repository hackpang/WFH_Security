package com.wfhsecurity.vo;

import lombok.Data;

import java.util.List;

/**
 * 用户配置vo
 */
@Data
public class UserConfigUpdateVo {

    /**
     * 需要更新的id
     */
    private String openId;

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
