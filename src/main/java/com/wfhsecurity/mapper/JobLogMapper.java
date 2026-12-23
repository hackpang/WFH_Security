package com.wfhsecurity.mapper;

import com.wfhsecurity.entity.JobLog;
import java.util.List;

/**
 * 执行 {@code Wfh_Security_Job_Log} 的 MyBatis SQL 映射。
 */
public interface JobLogMapper {

    int insert(JobLog jobLog);

    JobLog selectById(String jobId);

    List<JobLog> selectAll();

    /**
     * 整行更新；实体中为 null 的可空字段会写入数据库 NULL。
     */
    int updateById(JobLog jobLog);

    int deleteById(String jobId);

    List<JobLog> selectByIdAndStatus(String jobId, Integer status);

    List<JobLog> selectByOpenId(String openId);

    void deleteByJobIds(List<String> deleteIds);
}
