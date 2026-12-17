package com.wfhsecurity.repository;

import com.wfhsecurity.entity.WechatUser;
import com.wfhsecurity.mapper.WechatUserMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 微信用户表的数据访问入口；不承载注册或提醒业务逻辑。
 */
@Repository
public class WechatUserRepository {

    private final WechatUserMapper mapper;

    public WechatUserRepository(WechatUserMapper mapper) {
        this.mapper = mapper;
    }

    public int insert(WechatUser user) {
        return mapper.insert(user);
    }

    public WechatUser selectById(String openId) {
        return mapper.selectById(openId);
    }

    public List<WechatUser> selectAll() {
        return mapper.selectAll();
    }

    /**
     * 整行更新；null 会清空数据库中的对应可空字段。
     */
    public int updateById(WechatUser user) {
        return mapper.updateById(user);
    }

    public int deleteById(String openId) {
        return mapper.deleteById(openId);
    }
}
