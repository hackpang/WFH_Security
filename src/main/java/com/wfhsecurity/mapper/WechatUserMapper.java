package com.wfhsecurity.mapper;

import com.wfhsecurity.entity.WechatUser;
import java.util.List;

/**
 * 执行 {@code Wfh_Security_Wechat_User} 的 MyBatis SQL 映射。
 */
public interface WechatUserMapper {

    int insert(WechatUser user);

    WechatUser selectById(String openId);

    List<WechatUser> selectAll();

    /**
     * 整行更新；实体中为 null 的可空字段会写入数据库 NULL。
     */
    int updateById(WechatUser user);

    int deleteById(String openId);
}
