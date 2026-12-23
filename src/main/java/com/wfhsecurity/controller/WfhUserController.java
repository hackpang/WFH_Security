package com.wfhsecurity.controller;


import com.alibaba.fastjson2.JSON;
import com.wfhsecurity.constant.WfhConstants;
import com.wfhsecurity.dto.WechatUserDto;
import com.wfhsecurity.entity.Response;
import com.wfhsecurity.enums.ReturnCodeEnum;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Objects;

import com.wfhsecurity.service.UserService;
import com.wfhsecurity.vo.UserConfigUpdateVo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.BooleanUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/wfh/user")
@RestController
@Slf4j
public class WfhUserController {

    @Autowired
    private UserService userService;


    /**
     * 用户注册
     * 后端获取wx.login()返回的临时登录凭证code，调用微信接口获取openid和session_key
     * @param temporaryCode
     * @return
     */
    @PostMapping("/register")
    public Response<WechatUserDto> registerUser(@RequestParam String temporaryCode) {
        try {
            log.info("[WfhUserController.registerUser] param: {}", temporaryCode);
            if (temporaryCode == null || temporaryCode.isEmpty()) {
                Response<WechatUserDto> response = new Response<>();
                response.setCode(ReturnCodeEnum.FAIL.getCode());
                response.setMessage(WfhConstants.TEMP_CODE_NOT_NULL);
                return response;
            }
            // 调用微信接口获取openid和session_key
            // 这里省略具体实现，假设获取成功
            String openId = generateRandomString();
            String openName = openId + "testName";
            WechatUserDto wechatUserDto = userService.userRegister(openId, openName);

            Response<WechatUserDto> response = new Response<>();
            response.setCode(ReturnCodeEnum.SUCCESS.getCode());
            response.setMessage(ReturnCodeEnum.SUCCESS.getDesc());
            response.setData(wechatUserDto);
            return response;
        } catch (Exception e){
            log.error("[WfhUserController.registerUser] error: {}", e.getMessage(), e);
            Response<WechatUserDto> response = new Response<>();
            response.setCode(ReturnCodeEnum.FAIL.getCode());
            response.setMessage("注册失败，请稍后再试");
            return response;
        }
    }

    /**
     * 更新用户配置
     * @param userConfigUpdateVo
     * @return
     */
    @PostMapping("/upsertUserConfig")
    public Response<String> upsertUserConfig(@RequestBody UserConfigUpdateVo userConfigUpdateVo){
        log.info("[WfhUserController.upsertUserConfig] param: {}", JSON.toJSONString(userConfigUpdateVo));
        try {
            Response<String> response = new Response<>();
            // 验证用户配置参数是否合法
            validateUserConfig(userConfigUpdateVo);
            //更新用户配置参数
            Boolean result = userService.upsertUserConfig(userConfigUpdateVo);
            if (BooleanUtils.isTrue(result)) {
                response.setCode(ReturnCodeEnum.SUCCESS.getCode());
                response.setMessage(ReturnCodeEnum.SUCCESS.getDesc());
                response.setData("用户配置更新成功");
                return response;
            } else {
                response.setCode(ReturnCodeEnum.FAIL.getCode());
                response.setMessage("用户配置更新失败，请稍后再试");
                return response;
            }
        } catch (Exception e){
            log.error("[WfhUserController.upsertUserConfig] error: {}", e.getMessage(), e);
            Response<String> response = new Response<>();
            response.setCode(ReturnCodeEnum.FAIL.getCode());
            response.setMessage("用户配置更新失败，请稍后再试");
            return response;
        }
    }

    private void validateUserConfig(UserConfigUpdateVo userConfigUpdateVo) {
        //1.非空检查
        if (Objects.isNull(userConfigUpdateVo)
                || StringUtils.isBlank(userConfigUpdateVo.getOpenId())
                || CollectionUtils.isEmpty(userConfigUpdateVo.getWeeks())
                || CollectionUtils.isEmpty(userConfigUpdateVo.getHours())
                || StringUtils.isBlank(userConfigUpdateVo.getEmergencyContactPhone())) {
            throw new IllegalArgumentException("用户配置有缺失，请检查参数");
        }

        //用户配置的紧急联系人手机号格式检查
        if (userConfigUpdateVo.getEmergencyContactPhone().length() > 2){
            throw new IllegalArgumentException("紧急联系人手机号不能大于2个");
        }
        Arrays.stream(userConfigUpdateVo.getEmergencyContactPhone().split(",")).forEach(phone -> {
            if (!phone.matches("^1[3-9]\\d{9}$")) {
                throw new IllegalArgumentException("紧急联系人手机号格式不正确，请检查参数");
            }
        });

        if (StringUtils.isNotBlank(userConfigUpdateVo.getImportantHelperPhone())) {
            //用户配置的同事手机号格式检查
            if (userConfigUpdateVo.getImportantHelperPhone().length() > 2){
                throw new IllegalArgumentException("同事不能大于2个");
            }
            Arrays.stream(userConfigUpdateVo.getImportantHelperPhone().split(",")).forEach(phone -> {
                if (!phone.matches("^1[3-9]\\d{9}$")) {
                    throw new IllegalArgumentException("同事手机号格式不正确，请检查参数");
                }
            });
        }

        //weeks值检查
        for (Integer week : userConfigUpdateVo.getWeeks()) {
            if (week < 1 || week > 7) {
                throw new IllegalArgumentException("weeks值不合法，请检查参数");
            }
        }
        //不能有重复的week值
        if (userConfigUpdateVo.getWeeks().size() != userConfigUpdateVo.getWeeks().stream().distinct().count()) {
            throw new IllegalArgumentException("weeks值不能有重复，请检查参数");
        }
        //weeks不能超过7个
        if (userConfigUpdateVo.getWeeks().size() > 7) {
            throw new IllegalArgumentException("weeks值不能超过7个，请检查参数");
        }


        //hours值检查
        for (Integer hour : userConfigUpdateVo.getHours()) {
            if (hour < 0 || hour > 23) {
                throw new IllegalArgumentException("hours值不合法，请检查参数");
            }
        }
        //hours重复值检查
        if(userConfigUpdateVo.getHours().size() != userConfigUpdateVo.getHours().stream().distinct().count()) {
            throw new IllegalArgumentException("hours值不能有重复，请检查参数");
        }
        //hours不能超过3个
        if (userConfigUpdateVo.getHours().size() > 3) {
            throw new IllegalArgumentException("hours值不能超过3个，请检查参数");
        }

    }


    /**
     * TODO 临时代码，后面删除
     * @return
     */
    private String generateRandomString() {
        String letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        String digits = "0123456789";
        String characters = letters + digits;
        SecureRandom random = new SecureRandom();
        char[] randomCharacters = new char[30];
        for (int i = 0; i < randomCharacters.length; i++) {
            randomCharacters[i] = characters.charAt(random.nextInt(characters.length()));
        }
        int letterIndex = random.nextInt(randomCharacters.length);
        int digitIndex = random.nextInt(randomCharacters.length - 1);
        if (digitIndex >= letterIndex) {
            digitIndex++;
        }
        randomCharacters[letterIndex] = letters.charAt(random.nextInt(letters.length()));
        randomCharacters[digitIndex] = digits.charAt(random.nextInt(digits.length()));
        return new String(randomCharacters);
    }
}
