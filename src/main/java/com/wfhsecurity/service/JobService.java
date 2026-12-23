package com.wfhsecurity.service;

import com.alibaba.fastjson2.JSON;
import com.wfhsecurity.dto.UserConfigDto;
import com.wfhsecurity.entity.JobLog;
import com.wfhsecurity.entity.JobLogArchive;
import com.wfhsecurity.entity.WechatUser;
import com.wfhsecurity.enums.JobStatusEnum;
import com.wfhsecurity.enums.SendFlagEnum;
import com.wfhsecurity.enums.UserStatusEnum;
import com.wfhsecurity.repository.JobLogArchiveRepository;
import com.wfhsecurity.repository.JobLogRepository;
import com.wfhsecurity.repository.WechatUserRepository;
import com.wfhsecurity.utils.WFHCommonUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

/**
 * 定时任务相关service
 */
@Service
@Slf4j
public class JobService {

    @Autowired
    private WechatUserRepository wechatUserRepository;

    @Autowired
    private JobLogRepository jobLogRepository;

    @Autowired
    private JobLogArchiveRepository jobLogArchiveRepository;


    /**
     * 生成提醒任务详情，有两个触发点
     * 1.用户修改配置或者新增配置后，立即生成提醒任务详情
     * 2.每天的定时任务扫描后会生成
     *
     * @param openId 用户的openid
     * @return
     */
    @Async("WfhTaskExecutor")
    public CompletableFuture<Void> generateJobDetail(String openId) {
        log.info("[JobService.generateJobDetail] generate job detail for openId: {}", openId);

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
        //先将已有的任务查询出来，然后归档后再生成新的任务
        archiveJobLog(openId);

        //判断是否在本次生成的范围之内
        UserConfigDto config = JSON.parseObject(wechatUser.getUserConfig(), UserConfigDto.class);
        if (!judgeWhetherGenerateJobDetail(config)) {
            return CompletableFuture.completedFuture(null);
        }
        //根据用户的配置构造新的提醒任务
        if (CollectionUtils.isEmpty(config.getHours())
                || StringUtils.isBlank(config.getEmergencyContactPhone())) {
            log.info("[UserService.generateJobDetail] user config hours is empty or emergency contact phone is blank, skip generating job detail for openId: {}", openId);
            return CompletableFuture.completedFuture(null);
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

        return CompletableFuture.completedFuture(null);
    }

    /**
     * 归档已有任务到归档表中
     * @param openId
     */
    private void archiveJobLog(String openId) {
        List<JobLog> jobLogs = jobLogRepository.selectByOpenId(openId);
        //如果没有任务记录，则直接返回
        if (CollectionUtils.isEmpty(jobLogs)) {
            return;
        }
        //构造归档任务记录
        List<JobLogArchive> archivedJobs = jobLogs.stream().map(item -> {
            JobLogArchive logArchive = new JobLogArchive();
            BeanUtils.copyProperties(item, logArchive);
            logArchive.setJobStatus(JobStatusEnum.ARCHIVE_SUCCESS.getStatusCode());
            return logArchive;
        }).collect(Collectors.toList());

        //删除已有的任务记录
        List<String> deleteIds = jobLogs.stream().map(JobLog::getJobId).collect(Collectors.toList());
        jobLogRepository.deleteByJobIds(deleteIds);
        //添加记录到归档表中
        jobLogArchiveRepository.insertAll(archivedJobs);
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
