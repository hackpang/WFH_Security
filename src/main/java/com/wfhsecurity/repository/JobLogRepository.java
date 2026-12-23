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

    public List<JobLog> selectByIdAndStatus(String jobId, Integer status) {
        return mapper.selectByIdAndStatus(jobId, status);
    }

    /**
     * 通过用户的openId查询该用户的所有任务记录
     * @param openId
     * @return
     */
    public List<JobLog> selectByOpenId(String openId) {
        return mapper.selectByOpenId(openId);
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

    /**
     * 批量删除任务记录
     * @param deleteIds
     */
    public void deleteByJobIds(List<String> deleteIds) {
        mapper.deleteByJobIds(deleteIds);
    }
}
