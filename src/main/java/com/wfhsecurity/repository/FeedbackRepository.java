package com.wfhsecurity.repository;

import com.wfhsecurity.entity.Feedback;
import com.wfhsecurity.mapper.FeedbackMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 用户反馈表的数据访问入口。
 */
@Repository
public class FeedbackRepository {

    private final FeedbackMapper mapper;

    public FeedbackRepository(FeedbackMapper mapper) {
        this.mapper = mapper;
    }

    public int insert(Feedback feedback) {
        return mapper.insert(feedback);
    }

    public Feedback selectById(String feedbackId) {
        return mapper.selectById(feedbackId);
    }

    public List<Feedback> selectAll() {
        return mapper.selectAll();
    }

    /**
     * 整行更新；null 会清空数据库中的对应可空字段。
     */
    public int updateById(Feedback feedback) {
        return mapper.updateById(feedback);
    }

    public int deleteById(String feedbackId) {
        return mapper.deleteById(feedbackId);
    }
}
