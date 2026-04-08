package com.valerie.voteproject.service;

import com.valerie.voteproject.domain.entity.Activity;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 活动表 服务类
 * </p>
 *
 * @author Valerie
 * @since 2026-3-22
 */
public interface ActivityService extends IService<Activity> {
    Activity insert(Activity activity);
    boolean addActivity(Activity activity, Integer adminId);
}
