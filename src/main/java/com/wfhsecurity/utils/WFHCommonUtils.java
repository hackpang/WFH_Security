package com.wfhsecurity.utils;

/**
 * 通用工具类
 */
public class WFHCommonUtils {

    //任务id，生成规则为(YYMMDD+timeStamp+紧急联系人手机号后4位+设定的时间
    public static String generateJobId(String emergencyContactPhone, Integer hour) {
        String phoneSuffix = emergencyContactPhone.length() >= 4 ? emergencyContactPhone.substring(emergencyContactPhone.length() - 4) : emergencyContactPhone;
        String datePart = java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("yyMMdd"));
        long timestamp = System.currentTimeMillis();
        return datePart + timestamp + phoneSuffix + hour;
    }
}
