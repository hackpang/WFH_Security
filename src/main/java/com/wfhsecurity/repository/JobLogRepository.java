package com.wfhsecurity.repository;

import com.wfhsecurity.entity.JobLog;
import com.wfhsecurity.mapper.JobLogMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 待处理提醒任务表的数据访问入口。
 */
@Repository
public class JobLogRepository {

    private final JobLogMapper mapper;

    public JobLogRepository(JobLogMapper mapper) {
        this.mapper = mapper;
    }

    public int insert(JobLog jobLog) {
        return mapper.insert(jobLog);
    }

    public JobLog selectById(String jobId) {
        return mapper.selectById(jobId);
    }

    public List<JobLog> selectAll() {
        return mapper.selectAll();
    }

    /**
     * 整行更新；null 会清空数据库中的对应可空字段。
     */
    public int updateById(JobLog jobLog) {
        return mapper.updateById(jobLog);
    }

    public int deleteById(String jobId) {
        return mapper.deleteById(jobId);
    }
}
