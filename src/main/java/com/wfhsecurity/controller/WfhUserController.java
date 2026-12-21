package com.wfhsecurity.controller;


import com.alibaba.fastjson2.JSON;
import com.wfhsecurity.constant.WfhConstants;
import com.wfhsecurity.dto.WechatUserDto;
import com.wfhsecurity.entity.Response;
import com.wfhsecurity.enums.ReturnCodeEnum;
import java.security.SecureRandom;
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
            if (Objects.isNull(userConfigUpdateVo)
                    || StringUtils.isBlank(userConfigUpdateVo.getOpenId())
                    || CollectionUtils.isEmpty(userConfigUpdateVo.getWeeks())
                    || CollectionUtils.isEmpty(userConfigUpdateVo.getHours())
                    || StringUtils.isBlank(userConfigUpdateVo.getEmergencyContactPhone())) {
                Response<String> response = new Response<>();
                response.setCode(ReturnCodeEnum.FAIL.getCode());
                response.setMessage("用户配置有缺失，请检查后重新提交");
                return response;
            }

            Boolean result = userService.upsertUserConfig(userConfigUpdateVo);
            if (BooleanUtils.isTrue(result)) {
                Response<String> response = new Response<>();
                response.setCode(ReturnCodeEnum.SUCCESS.getCode());
                response.setMessage(ReturnCodeEnum.SUCCESS.getDesc());
                response.setData("用户配置更新成功");
                return response;
            } else {
                Response<String> response = new Response<>();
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
