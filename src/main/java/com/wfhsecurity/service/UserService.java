package com.wfhsecurity.service;


import com.wfhsecurity.dto.WechatUserDto;
import com.wfhsecurity.entity.WechatUser;
import com.wfhsecurity.enums.UserStatusEnum;
import com.wfhsecurity.repository.WechatUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;

/**
 * 用户操作相关service
 */
@Service
public class UserService {

    @Autowired
    private WechatUserRepository wechatUserRepository;

    public WechatUserDto userRegister(String openId, String openName) {
        if (openId == null || openId.isEmpty() || openName == null || openName.isEmpty()) {
            throw new IllegalArgumentException("OpenId and OpenName cannot be null or empty");
        }
        WechatUserDto userDto = new WechatUserDto();
        //首先查询是否已经注册过了，已经注册过则直接返回
        WechatUser wechatUser = wechatUserRepository.selectById(openId);
        if (Objects.isNull(wechatUser)) {
            //如果没有注册过，则进行注册
            wechatUser = new WechatUser();
            wechatUser.setOpenId(openId);
            wechatUser.setOpenName(openName);
            wechatUser.setUserStatus(UserStatusEnum.NORMAL.getCode()); // 设置默认状态为1，表示正常
            wechatUserRepository.insert(wechatUser);
            userDto.setOpenId(openId);
            userDto.setOpenName(openName);
            userDto.setUserStatus(UserStatusEnum.NORMAL.getCode());
            return userDto;
        } else {
            //如果已经注册过，则直接返回,配置也需要一并带回去
            userDto.setOpenId(wechatUser.getOpenId());
            userDto.setOpenName(wechatUser.getOpenName());
            userDto.setUserStatus(wechatUser.getUserStatus());
            userDto.setUserConfig(wechatUser.getUserConfig());
            return userDto;
        }
    }
}
