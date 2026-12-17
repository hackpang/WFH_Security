package com.wfhsecurity.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

/**
 * 扫描数据库 Mapper 接口，由 MyBatis 创建代理实现。
 */
@Configuration
@MapperScan("com.wfhsecurity.mapper")
public class MyBatisConfig {
}
