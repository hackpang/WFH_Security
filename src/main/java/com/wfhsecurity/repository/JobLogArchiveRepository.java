package com.wfhsecurity.repository;

import com.wfhsecurity.entity.JobLogArchive;
import com.wfhsecurity.mapper.JobLogArchiveMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 已处理提醒任务归档表的数据访问入口。
 */
@Repository
public class JobLogArchiveRepository {

    private final JobLogArchiveMapper mapper;

    public JobLogArchiveRepository(JobLogArchiveMapper mapper) {
        this.mapper = mapper;
    }

    public int insert(JobLogArchive jobLogArchive) {
        return mapper.insert(jobLogArchive);
    }

    public JobLogArchive selectById(String jobId) {
        return mapper.selectById(jobId);
    }

    public List<JobLogArchive> selectAll() {
        return mapper.selectAll();
    }

    /**
     * 整行更新；null 会清空数据库中的对应可空字段。
     */
    public int updateById(JobLogArchive jobLogArchive) {
        return mapper.updateById(jobLogArchive);
    }

    public int deleteById(String jobId) {
        return mapper.deleteById(jobId);
    }

    public void insertAll(List<JobLogArchive> archivedJobs) {
        mapper.insertAll(archivedJobs);
    }
}
