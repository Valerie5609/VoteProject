package com.valerie.voteproject.service.impl;

import com.valerie.voteproject.domain.entity.Group;
import com.valerie.voteproject.mapper.GroupMapper;
import com.valerie.voteproject.service.GroupService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 分组表 服务实现类
 * </p>
 *
 * @author Valerie
 * @since 2026-3-22
 */
@Service
public class GroupServiceImpl extends ServiceImpl<GroupMapper, Group> implements GroupService {
    @Autowired
    private GroupMapper groupMapper;


    @Override
    public Boolean deleteById(Integer gpId) {
        int data = groupMapper.deleteById(gpId);
        return data > 0;
    }

    @Override
    public Group insert(Group group) {
        groupMapper.insert(group);
        return group;
    }

    @Override
    public Boolean addGroup(Group group, Integer activityId) {
        group.setActivityId(activityId);
        this.insert(group);
        return true;
    }
}
