package com.wfhsecurity.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Component;

import java.util.concurrent.*;

@Configuration
@EnableAsync
@Slf4j
public class WfhSecurityThreadPool {
    //创建一个线程池，给整个项目来使用
    private static final int CORE_POOL_SIZE = 10;
    private static final int MAX_POOL_SIZE = 50;
    private static final int KEEP_ALIVE_TIME = 60;
    private static final int AWAIT_TERMINATION_SECONDS = 30;
    private static final int QUEUE_CAPACITY = 500;

    @Bean("WfhTaskExecutor")
    public ThreadPoolTaskExecutor wfhTaskExecutor() {
        log.info("[WfhSecurityThreadPool.wfhTaskExecutor] 开始初始化线程池实例");
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        //设置线程池的核心参数
        executor.setCorePoolSize(CORE_POOL_SIZE);
        executor.setMaxPoolSize(MAX_POOL_SIZE);
        executor.setKeepAliveSeconds(KEEP_ALIVE_TIME);
        executor.setQueueCapacity(QUEUE_CAPACITY);
        executor.setThreadNamePrefix("WfhTaskExecutor-");
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());

        //应用关闭时等待已提交的任务完成
        executor.setWaitForTasksToCompleteOnShutdown(true);
        executor.setAwaitTerminationSeconds(AWAIT_TERMINATION_SECONDS);
        return executor;
    }
}
