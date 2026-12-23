package com.wfhsecurity.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import com.alibaba.fastjson2.JSON;
import com.wfhsecurity.entity.Feedback;
import com.wfhsecurity.entity.JobLog;
import com.wfhsecurity.entity.JobLogArchive;
import com.wfhsecurity.entity.WechatUser;
import java.time.LocalDateTime;
import java.util.Arrays;

import com.wfhsecurity.vo.UserConfigUpdateVo;
import org.assertj.core.util.Lists;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * 使用独立内存 H2 验证 Repository，不访问真实 MySQL 数据。
 */
@SpringBootTest
@ActiveProfiles("test")
class DatabaseRepositoryTests {

    private static final String OPEN_ID = "oRepositoryTest";
    private static final String JOB_ID = "job-repository-test";
    private static final String ARCHIVE_JOB_ID = "archive-repository-test";
    private static final String ARCHIVE_JOB_ID_2 = "archive-repository-test-2";
    private static final String FEEDBACK_ID = "feedback-repository-test";

    @Autowired
    private WechatUserRepository wechatUserRepository;

    @Autowired
    private JobLogRepository jobLogRepository;

    @Autowired
    private JobLogArchiveRepository jobLogArchiveRepository;

    @Autowired
    private FeedbackRepository feedbackRepository;

    @BeforeEach
    @AfterEach
    void cleanRepositoryTestRows() {
        wechatUserRepository.deleteById(OPEN_ID);
        jobLogRepository.deleteById(JOB_ID);
        jobLogArchiveRepository.deleteById(ARCHIVE_JOB_ID);
        jobLogArchiveRepository.deleteById(ARCHIVE_JOB_ID_2);
        feedbackRepository.deleteById(FEEDBACK_ID);
    }

    @Test
    void wechatUserRepositorySupportsCrudAndNullUpdates() {
        WechatUser user = new WechatUser();
        user.setOpenId(OPEN_ID);
        user.setOpenName("Repository test");
        user.setUserConfig("{\"hours\":[\"8\"]}");
        user.setUserStatus(1);
        user.setExtInfo("initial");

        assertEquals(1, wechatUserRepository.insert(user));
        WechatUser inserted = wechatUserRepository.selectById(OPEN_ID);
        assertNotNull(inserted);
        assertNotNull(inserted.getGmtCreatedTime());
        assertEquals(1, wechatUserRepository.selectAll().size());

        user.setOpenName(null);
        user.setUserConfig(null);
        user.setExtInfo("updated");
        assertEquals(1, wechatUserRepository.updateById(user));

        WechatUser updated = wechatUserRepository.selectById(OPEN_ID);
        assertNull(updated.getOpenName());
        assertNull(updated.getUserConfig());
        assertEquals("updated", updated.getExtInfo());
        assertEquals(1, wechatUserRepository.deleteById(OPEN_ID));
        assertNull(wechatUserRepository.selectById(OPEN_ID));
    }

    @Test
    void jobLogRepositorySupportsCrudAndNullUpdates() {
        JobLog jobLog = new JobLog();
        jobLog.setJobId(JOB_ID);
        jobLog.setOpenId(OPEN_ID);
        jobLog.setOpenName("Repository test");
        jobLog.setSendFlag(false);
        jobLog.setUserConfig("{\"hours\":[\"8\"]}");
        jobLog.setExtInfo("initial");
        jobLog.setExecuteTime(LocalDateTime.of(2026, 12, 15, 8, 0));

        assertEquals(1, jobLogRepository.insert(jobLog));
        JobLog inserted = jobLogRepository.selectById(JOB_ID);
        assertNotNull(inserted);
        assertNotNull(inserted.getGmtCreateTime());
        assertEquals(jobLog.getExecuteTime(), inserted.getExecuteTime());
        assertEquals(1, jobLogRepository.selectAll().size());

        jobLog.setOpenName(null);
        jobLog.setUserConfig(null);
        jobLog.setExtInfo("updated");
        assertEquals(1, jobLogRepository.updateById(jobLog));

        JobLog updated = jobLogRepository.selectById(JOB_ID);
        assertNull(updated.getOpenName());
        assertNull(updated.getUserConfig());
        assertEquals("updated", updated.getExtInfo());
        assertEquals(1, jobLogRepository.deleteById(JOB_ID));
        assertNull(jobLogRepository.selectById(JOB_ID));
    }

    @Test
    void jobLogArchiveRepositorySupportsCrudAndNullUpdates() {
        JobLogArchive archive = new JobLogArchive();
        archive.setJobId(ARCHIVE_JOB_ID);
        archive.setOpenId(OPEN_ID);
        archive.setOpenName("Repository test");
        archive.setSendFlag(true);
        archive.setUserConfig("{\"hours\":[\"8\"]}");
        archive.setJobStatus(2);
        archive.setExtInfo("initial");
        archive.setExecuteTime(LocalDateTime.of(2026, 12, 15, 9, 0));

        assertEquals(1, jobLogArchiveRepository.insert(archive));
        JobLogArchive inserted = jobLogArchiveRepository.selectById(ARCHIVE_JOB_ID);
        assertNotNull(inserted);
        assertEquals(2, inserted.getJobStatus());
        assertNotNull(inserted.getGmtCreateTime());
        assertEquals(1, jobLogArchiveRepository.selectAll().size());

        archive.setOpenName(null);
        archive.setExtInfo(null);
        assertEquals(1, jobLogArchiveRepository.updateById(archive));

        JobLogArchive updated = jobLogArchiveRepository.selectById(ARCHIVE_JOB_ID);
        assertNull(updated.getOpenName());
        assertNull(updated.getExtInfo());
        assertEquals(1, jobLogArchiveRepository.deleteById(ARCHIVE_JOB_ID));
        assertNull(jobLogArchiveRepository.selectById(ARCHIVE_JOB_ID));
    }

    @Test
    void jobLogArchiveRepositorySupportsBatchInsert() {
        JobLogArchive first = createArchive(ARCHIVE_JOB_ID);
        JobLogArchive second = createArchive(ARCHIVE_JOB_ID_2);

        jobLogArchiveRepository.insertAll(Arrays.asList(first, second));

        assertEquals(2, jobLogArchiveRepository.selectAll().size());
        assertNotNull(jobLogArchiveRepository.selectById(ARCHIVE_JOB_ID));
        assertNotNull(jobLogArchiveRepository.selectById(ARCHIVE_JOB_ID_2));
    }

    private JobLogArchive createArchive(String jobId) {
        JobLogArchive archive = new JobLogArchive();
        archive.setJobId(jobId);
        archive.setOpenId(OPEN_ID);
        archive.setOpenName("Repository test");
        archive.setSendFlag(true);
        archive.setUserConfig("{\"hours\":[\"8\"]}");
        archive.setJobStatus(2);
        archive.setExecuteTime(LocalDateTime.of(2026, 12, 15, 9, 0));
        return archive;
    }

    @Test
    void feedbackRepositorySupportsCrudAndNullUpdates() {
        Feedback feedback = new Feedback();
        feedback.setFeedbackId(FEEDBACK_ID);
        feedback.setOpenId(OPEN_ID);
        feedback.setOpenName("Repository test");
        feedback.setFeedBackMsg("Initial feedback");
        feedback.setFeedbackStatus(0);
        feedback.setFeedbackFlow(1);
        feedback.setExtInfo("initial");

        assertEquals(1, feedbackRepository.insert(feedback));
        Feedback inserted = feedbackRepository.selectById(FEEDBACK_ID);
        assertNotNull(inserted);
        assertEquals("Initial feedback", inserted.getFeedBackMsg());
        assertNotNull(inserted.getGmtCreateTime());
        assertEquals(1, feedbackRepository.selectAll().size());

        feedback.setOpenName(null);
        feedback.setExtInfo(null);
        feedback.setFeedBackMsg("Updated feedback");
        assertEquals(1, feedbackRepository.updateById(feedback));

        Feedback updated = feedbackRepository.selectById(FEEDBACK_ID);
        assertNull(updated.getOpenName());
        assertNull(updated.getExtInfo());
        assertEquals("Updated feedback", updated.getFeedBackMsg());
        assertEquals(1, feedbackRepository.deleteById(FEEDBACK_ID));
        assertNull(feedbackRepository.selectById(FEEDBACK_ID));
    }

}
