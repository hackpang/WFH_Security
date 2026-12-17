package com.wfhsecurity.controller;


import com.wfhsecurity.constant.WfhConstants;
import com.wfhsecurity.entity.Response;
import com.wfhsecurity.enums.ReturnCodeEnum;
import java.security.SecureRandom;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/wfh/user")
public class WfhUserController {


    /**
     * 用户注册
     * 后端获取wx.login()返回的临时登录凭证code，调用微信接口获取openid和session_key
     * @param temporaryCode
     * @return
     */
    @PostMapping("/register")
    public Response<String> registerUser(String temporaryCode) {
        if (temporaryCode == null || temporaryCode.isEmpty()) {
            Response<String> response = new Response<>();
            response.setCode(ReturnCodeEnum.FAIL.getCode());
            response.setMessage(WfhConstants.TEMP_CODE_NOT_NULL);
            return response;
        }
        // 调用微信接口获取openid和session_key
        // 这里省略具体实现，假设获取成功
        Response<String> response = new Response<>();
        response.setCode(ReturnCodeEnum.SUCCESS.getCode());
        response.setMessage(ReturnCodeEnum.SUCCESS.getDesc());
        response.setData(generateRandomString());
        return response;
    }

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
