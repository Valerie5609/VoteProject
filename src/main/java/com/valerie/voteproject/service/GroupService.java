package com.valerie.voteproject.service;

import com.valerie.voteproject.domain.entity.Group;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 分组表 服务类
 * </p>
 *
 * @author Valerie
 * @since 2026-3-22
 */
public interface GroupService extends IService<Group> {

    Boolean deleteById(Integer gpId);

    Group insert(Group group);

    Boolean addGroup(Group group, Integer activityId);
}
