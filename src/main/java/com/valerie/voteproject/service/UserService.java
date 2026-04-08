package com.valerie.voteproject.service;

import com.valerie.voteproject.domain.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 用户 服务类
 * </p>
 *
 * @author Valerie
 * @since 2026-3-22
 */
public interface UserService extends IService<User> {

    User insert(User user);
}
