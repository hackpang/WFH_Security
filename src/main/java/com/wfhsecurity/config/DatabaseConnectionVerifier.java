package com.wfhsecurity.config;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;
import javax.sql.DataSource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

/**
 * 应用启动时验证数据库连接；数据库不可用时中止 Spring 容器初始化。
 */
@Slf4j
@Component
public class DatabaseConnectionVerifier implements InitializingBean {

    private final DataSource dataSource;

    public DatabaseConnectionVerifier(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void afterPropertiesSet() {
        log.info("Checking database connection before application startup.");
        try (Connection connection = dataSource.getConnection()) {
            DatabaseMetaData metadata = connection.getMetaData();
            log.info("Database connection established. product={}, version={}",
                    metadata.getDatabaseProductName(), metadata.getDatabaseProductVersion());
        } catch (SQLException exception) {
            log.error("Database connection failed; application startup will abort.", exception);
            throw new IllegalStateException(
                    "Unable to connect to the configured database; application startup aborted.",
                    exception);
        }
    }
}
