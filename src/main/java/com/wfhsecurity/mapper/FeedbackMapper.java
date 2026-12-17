package com.wfhsecurity.mapper;

import com.wfhsecurity.entity.Feedback;
import java.util.List;

/**
 * 执行 {@code Wfh_Security_Feedback} 的 MyBatis SQL 映射。
 */
public interface FeedbackMapper {

    int insert(Feedback feedback);

    Feedback selectById(String feedbackId);

    List<Feedback> selectAll();

    /**
     * 整行更新；实体中为 null 的可空字段会写入数据库 NULL。
     */
    int updateById(Feedback feedback);

    int deleteById(String feedbackId);
}
