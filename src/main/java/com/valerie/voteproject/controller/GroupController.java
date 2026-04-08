package com.valerie.voteproject.controller;

import com.valerie.voteproject.Result;
import com.valerie.voteproject.domain.entity.Activity;
import com.valerie.voteproject.domain.entity.Candidate;
import com.valerie.voteproject.domain.entity.Group;
import com.valerie.voteproject.domain.entity.User;
import com.valerie.voteproject.mapper.ActivityMapper;
import com.valerie.voteproject.service.ActivityService;
import com.valerie.voteproject.service.GroupService;
import com.valerie.voteproject.util.constant.ActivityStatus;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.commons.lang3.Validate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

/**
 * <p>
 * 分组表 前端控制器
 * </p>
 *
 * @author Valerie
 * @since 2026-3-22
 */
@RestController
@Tag(name = "分组接口")
@RequestMapping("/sysGroup")
public class GroupController {
    @Autowired
    private GroupService groupService;
    @Autowired
    private ActivityService activityService;
    @Autowired
    private ActivityMapper activityMapper;


    @Operation(summary  = "新增数据")
    @PostMapping
    public Result<Boolean> add(Group group,String activityCode){
        //参数校验
        Validate.notNull(group,"参数不能为空");
        Activity one = activityService.lambdaQuery()
                .eq(Activity::getActivityCode, activityCode)
                .eq(Activity::getIsDelete, 0)
                .eq(Activity::getActivityStatus, ActivityStatus.JINXINGZHONG.getStatusId())
                .one();
        if (Objects.isNull(one)){
            return Result.fail("活动不存在");
        }

        Integer activityId = one.getActivityId();
        Integer applicantsNum = activityMapper.getApplicantsNum(activityId);

        if (one.getActivityNum()==applicantsNum){
            return Result.fail("活动人数已满,加入失败");
        }

        Boolean flag =  groupService.addGroup(group,activityId);
        return Result.ok(flag);
    }

    @Operation(summary = "通过主键删除数据")
    @DeleteMapping
    public Result<Boolean> deleteById(Integer gpId){
        try {
            boolean data = groupService.deleteById(gpId);
            return  Result.ok(data);
        } catch (Exception e) {
            throw new RuntimeException("删除失败,请稍后再试");
        }
    }
}
