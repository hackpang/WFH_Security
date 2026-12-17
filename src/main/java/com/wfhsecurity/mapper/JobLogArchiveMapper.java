package com.wfhsecurity.mapper;

import com.wfhsecurity.entity.JobLogArchive;
import java.util.List;

/**
 * 执行 {@code Wfh_Security_Job_Log_Archive} 的 MyBatis SQL 映射。
 */
public interface JobLogArchiveMapper {

    int insert(JobLogArchive jobLogArchive);

    JobLogArchive selectById(String jobId);

    List<JobLogArchive> selectAll();

    /**
     * 整行更新；实体中为 null 的可空字段会写入数据库 NULL。
     */
    int updateById(JobLogArchive jobLogArchive);

    int deleteById(String jobId);
}
