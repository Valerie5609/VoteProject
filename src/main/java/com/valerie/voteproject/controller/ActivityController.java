package com.valerie.voteproject.controller;
import com.valerie.voteproject.Result;
import com.valerie.voteproject.domain.entity.Activity;
import com.valerie.voteproject.domain.entity.User;
import com.valerie.voteproject.service.ActivityService;
import com.valerie.voteproject.service.UserService;
import com.valerie.voteproject.util.constant.UserType;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.commons.lang3.Validate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.Objects;

/**
 * <p>
 * 活动表 前端控制器
 * </p>
 *
 * @author Valerie
 * @since 2026-3-22
 */
@Tag(name = "投票活动接口")
//标记类为控制器，且所有方法返回值直接转为 JSON
@RestController
//定义接口的访问路径
@RequestMapping("/sysActivity")
public class ActivityController {
    @Autowired
    private UserService userService;
    @Autowired
    private ActivityService activityService;

    @Operation(summary = "增加投票活动")
    @PostMapping("/add")
    public Result<Boolean> add(Activity activity){
        Validate.notNull(activity.getUserId(),"不能为空");
        User user = userService.lambdaQuery()
                .eq(User::getUserId, activity.getUserId())
                .eq(User::getUserType, UserType.MANAGER.getTypeId())
                .one();

        if (Objects.isNull(user)){
            return Result.fail("该用户不存在");
        }

        boolean flag = activityService.addActivity(activity, activity.getUserId());
        return Result.ok(flag);
    }
}
