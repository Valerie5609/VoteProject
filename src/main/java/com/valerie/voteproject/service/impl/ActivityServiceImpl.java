package com.valerie.voteproject.service.impl;

import cn.hutool.core.util.IdUtil;
import com.valerie.voteproject.domain.entity.Activity;
import com.valerie.voteproject.domain.entity.User;
import com.valerie.voteproject.mapper.ActivityMapper;
import com.valerie.voteproject.service.ActivityService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.valerie.voteproject.service.UserService;
import com.valerie.voteproject.util.constant.ActivityStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 活动表 服务实现类
 * </p>
 *
 * @author Valerie
 * @since 2026-3-22
 */
@Service
public class ActivityServiceImpl extends ServiceImpl<ActivityMapper, Activity> implements ActivityService {
    @Autowired
    private UserService userService;
    @Autowired
    private ActivityMapper activityMapper;

    @Override
    public Activity insert(Activity activity) {
        activityMapper.insert(activity);
        return activity;
    }

    @Override
    public boolean addActivity(Activity activity, Integer adminId) {
        activity.setUserId(adminId);
        activity.setActivityCode(IdUtil.getSnowflake(0, 1).nextIdStr());
        activity.setActivityStatus(ActivityStatus.DAIFABU.getStatusId());
        this.insert(activity);
        return true;
    }
}
