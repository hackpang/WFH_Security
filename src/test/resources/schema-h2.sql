/*
 * 仅供 H2 集成测试初始化，
 * 禁止用于 Docker MySQL 或生产库。
 */
CREATE TABLE IF NOT EXISTS Wfh_Security_Wechat_User (
    open_id VARCHAR(50) PRIMARY KEY,
    open_name VARCHAR(100),
    user_config VARCHAR(255),
    user_status INT NOT NULL,
    job_last_update_time TIMESTAMP,
    ext_info VARCHAR(255),
    gmt_created_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    gmt_updated_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS Wfh_Security_Job_Log (
    job_id VARCHAR(50) PRIMARY KEY,
    open_id VARCHAR(50) NOT NULL,
    open_name VARCHAR(100),
    send_flag BOOLEAN NOT NULL,
    user_config VARCHAR(255),
    ext_info VARCHAR(255),
    gmt_create_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    gmt_update_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    execute_time TIMESTAMP NOT NULL
);

CREATE TABLE IF NOT EXISTS Wfh_Security_Job_Log_Archive (
    job_id VARCHAR(50) PRIMARY KEY,
    open_id VARCHAR(50) NOT NULL,
    open_name VARCHAR(100),
    send_flag BOOLEAN NOT NULL,
    user_config VARCHAR(255) NOT NULL,
    job_status INT NOT NULL,
    ext_info VARCHAR(255),
    gmt_create_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    gmt_update_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    execute_time TIMESTAMP NOT NULL
);

CREATE TABLE IF NOT EXISTS Wfh_Security_Feedback (
    feedback_id VARCHAR(50) PRIMARY KEY,
    open_id VARCHAR(50) NOT NULL,
    open_name VARCHAR(100),
    feed_back_msg TEXT NOT NULL,
    feedback_status INT NOT NULL,
    feedback_flow INT NOT NULL,
    ext_info VARCHAR(255),
    gmt_create_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    gmt_update_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
