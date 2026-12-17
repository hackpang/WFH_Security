package com.wfhsecurity.service;


import com.alibaba.fastjson2.JSON;
import com.wfhsecurity.dto.UserConfigDto;
import com.wfhsecurity.dto.WechatUserDto;
import com.wfhsecurity.entity.WechatUser;
import com.wfhsecurity.enums.UserStatusEnum;
import com.wfhsecurity.repository.WechatUserRepository;
import com.wfhsecurity.vo.UserConfigUpdateVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;

/**
 * 用户操作相关service
 */
@Slf4j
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

    public Boolean upsertUserConfig(UserConfigUpdateVo userConfigUpdateVo) {
        if (Objects.isNull(userConfigUpdateVo)) {
            throw new IllegalArgumentException("UserConfig cannot be null or empty");
        }
        //先查出来现有用户的配置
        WechatUser wechatUser = wechatUserRepository.selectById(userConfigUpdateVo.getOpenId());
        log.info("[UserService.upsertUserConfig] query existing user config: {}", JSON.toJSONString(wechatUser));
        //如果用户不存在，则抛出异常
        if (Objects.isNull(wechatUser)) {
            throw new RuntimeException("UserConfig is null");
        }
        UserConfigDto userConfig = new UserConfigDto();
        userConfig.setWeeks(userConfigUpdateVo.getWeeks());
        userConfig.setHours(userConfigUpdateVo.getHours());
        userConfig.setEmergencyContactPhone(userConfigUpdateVo.getEmergencyContactPhone());
        userConfig.setImportantHelperPhone(userConfigUpdateVo.getImportantHelperPhone());
        wechatUser.setUserConfig(JSON.toJSONString(userConfig));

        log.info("[UserService.upsertUserConfig] update user config: {}", JSON.toJSONString(wechatUser));
        int updateCount = wechatUserRepository.updateById(wechatUser);
        return true;

    }
}
