package com.wfhsecurity.service;


import com.alibaba.fastjson2.JSON;
import com.wfhsecurity.dto.UserConfigDto;
import com.wfhsecurity.dto.WechatUserDto;
import com.wfhsecurity.entity.JobLog;
import com.wfhsecurity.entity.WechatUser;
import com.wfhsecurity.enums.SendFlagEnum;
import com.wfhsecurity.enums.UserStatusEnum;
import com.wfhsecurity.repository.JobLogRepository;
import com.wfhsecurity.repository.WechatUserRepository;
import com.wfhsecurity.utils.WFHCommonUtils;
import com.wfhsecurity.vo.UserConfigUpdateVo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Objects;

/**
 * 用户操作相关service
 */
@Slf4j
@Service
public class UserService {

    @Autowired
    private WechatUserRepository wechatUserRepository;

    @Autowired
    private JobLogRepository jobLogRepository;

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


    /**
     * 更新用户配置，并立即生成提醒任务详情
     * @param userConfigUpdateVo
     * @return
     */
    @Transactional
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

        //更新用户配置后，立即生成提醒任务详情
        generateJobDetail(userConfigUpdateVo.getOpenId());

        return true;
    }

    /**
     * 生成提醒任务详情，有两个触发点
     * 1.用户修改配置或者新增配置后，立即生成提醒任务详情
     * 2.每天的定时任务扫描后会生成
     *
     * @param openId 用户的openid
     * @return
     */
    @Transactional
    public Void generateJobDetail(String openId) {
        log.info("[UserService.generateJobDetail] generate job detail for openId: {}", openId);
        if (openId == null || openId.isEmpty()) {
            throw new IllegalArgumentException("OpenId cannot be null or empty");
        }
        //1.先查出来用户最新的配置
        WechatUser wechatUser = wechatUserRepository.selectById(openId);
        if (Objects.isNull(wechatUser)) {
            throw new RuntimeException("User not found");
        }
        //如果用户配置为空或者状态为不可用，则不生成提醒任务
        if (StringUtils.isBlank(wechatUser.getUserConfig())
                || !UserStatusEnum.NORMAL.getCode().equals(wechatUser.getUserStatus())) {
            log.info("[UserService.generateJobDetail] user config is null or user status is not normal, skip generating job detail for openId: {}", openId);
            throw new RuntimeException("UserConfig is null");
        }
        //判断是否在本次生成的范围之内
        UserConfigDto config = JSON.parseObject(wechatUser.getUserConfig(), UserConfigDto.class);
        if (!judgeWhetherGenerateJobDetail(config)) {
            return null;
        }
        //根据用户的配置构造新的提醒任务
        if (CollectionUtils.isEmpty(config.getHours())
                || StringUtils.isBlank(config.getEmergencyContactPhone())) {
            log.info("[UserService.generateJobDetail] user config hours is empty or emergency contact phone is blank, skip generating job detail for openId: {}", openId);
            return null;
        }
        config.getHours().stream().forEach(hour -> {
            JobLog jobLog = new JobLog();
            jobLog.setOpenId(wechatUser.getOpenId());
            jobLog.setOpenName(wechatUser.getOpenName());
            jobLog.setUserConfig(wechatUser.getUserConfig());
            //将job的执行时间设置为今天的对应小时，分钟和秒都设置为0
            jobLog.setExecuteTime(java.time.LocalDateTime.now().withHour(hour).withMinute(0).withSecond(0).withNano(0));
            jobLog.setSendFlag(SendFlagEnum.NOT_SEND.getFlag());
            jobLog.setJobId(WFHCommonUtils.generateJobId(wechatUser.getOpenId(), hour));
            jobLogRepository.insert(jobLog);
        });

        // 更新用户的 jobLastUpdateTime 字段为当前时间
        wechatUser.setJobLastUpdateTime(java.time.LocalDateTime.now());
        int updateCount = wechatUserRepository.updateById(wechatUser);
        return null;
    }

    /**
     * 判断用户的配置是否在本次生成的范围之内
     * 逻辑：如果用户配置生成的星期包含今天，则返回true，否则返回false
     *
     * @param userConfig
     * @return
     */
    private Boolean judgeWhetherGenerateJobDetail(UserConfigDto userConfig) {

        List<Integer> weeks = userConfig.getWeeks();
        //获取今天是星期几，1-7分别表示周一到周日
        int todayWeek = java.time.LocalDate.now().getDayOfWeek().getValue();
        return weeks.contains(todayWeek);
    }
}
