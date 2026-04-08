package com.valerie.voteproject.controller;

import com.valerie.voteproject.Result;
import com.valerie.voteproject.domain.dto.VoteDTO;
import com.valerie.voteproject.domain.entity.Activity;
import com.valerie.voteproject.domain.entity.Group;
import com.valerie.voteproject.domain.entity.VoteRecord;
import com.valerie.voteproject.mapper.ActivityMapper;
import com.valerie.voteproject.mapper.VoteRecordMapper;
import com.valerie.voteproject.service.ActivityService;
import com.valerie.voteproject.service.GroupService;
import com.valerie.voteproject.service.VoteRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.commons.lang3.Validate;
import org.apache.ibatis.annotations.Select;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 投票记录表 前端控制器
 * </p>
 *
 * @author Valerie
 * @since 2026-3-22
 */
@RestController
@Tag(name = "用户投票")
@RequestMapping("/sysVoteRecord")
public class VoteRecordController {
    @Autowired
    private VoteRecordService voteRecordService;
    @Autowired
    private ActivityMapper activityMapper;
    @Autowired
    private ActivityService activityService;

    /*@Operation(summary = "投票记录")
    @PostMapping
    public Result<Boolean> addVote(VoteRecord voteRecord){
        Validate.notNull(voteRecord,"参数不能为空");

        Activity one = activityService.lambdaQuery()
                .eq(Activity::getUserId, voteRecord.getUserId())
                .eq(Activity::getActivityId, voteRecord.getActivityId())
                .eq(Activity::getIsDelete, 0)
                .one();

        if (one == null){
            return Result.fail("活动不存在");
        }

        Integer maxNum  = one.getUserNum();

        Integer used = Math.toIntExact(voteRecordService.lambdaQuery()
                .eq(VoteRecord::getActivityId, voteRecord.getActivityId())
                .eq(VoteRecord::getUserId, voteRecord.getUserId())
                .count());

        if (used >= maxNum){ return Result.fail("投票次数已用完"); }


        VoteRecord record = voteRecordService.lambdaQuery()
                .eq(VoteRecord::getActivityId, voteRecord.getActivityId())
                .eq(VoteRecord::getCid, voteRecord.getCid())
                .eq(VoteRecord::getUserId, voteRecord.getUserId())
                .one();

        if (Objects.nonNull(record)){
            return Result.fail("投票失败,每个候选人只能投一次");
        }

        boolean save = voteRecordService.save(voteRecord);
        return Result.ok(save);
    }*/


    @Operation(summary = "投票记录")
    @PostMapping
    public Result<Boolean> addVote(@RequestBody VoteDTO voteDTO){
        Validate.notNull(voteDTO, "参数不能为空");
        Validate.notEmpty(voteDTO.getCids(), "请选择候选人");

        Activity activity = activityService.lambdaQuery()
                .eq(Activity::getActivityId, voteDTO.getActivityId())
                .eq(Activity::getIsDelete, 0)
                .one();

        if (activity == null){
            return Result.fail("活动不存在");
        }

        Integer maxNum  = activity.getUserNum();

        if (voteDTO.getCids().size() > maxNum){
            return Result.fail("最多只能选择 " + maxNum + " 个候选人");
        }

        Integer used = Math.toIntExact(voteRecordService.lambdaQuery()
                .eq(VoteRecord::getActivityId, voteDTO.getActivityId())
                .eq(VoteRecord::getUserId, voteDTO.getUserId())
                .count());

        if (used >= maxNum){ return Result.fail("投票次数已用完"); }


        // 检查重复投票
        List<Integer> duplicated = voteDTO.getCids().stream().filter(cid ->
                voteRecordService.lambdaQuery()
                        .eq(VoteRecord::getActivityId, voteDTO.getActivityId())
                        .eq(VoteRecord::getCid, cid)
                        .eq(VoteRecord::getUserId, voteDTO.getUserId())
                        .exists()
        ).toList();

        if (!duplicated.isEmpty()){
            return Result.fail("已投过的候选人：" + duplicated);
        }

        // 保存投票记录
        List<VoteRecord> records = voteDTO.getCids().stream().map(cid -> {
            VoteRecord record = new VoteRecord();
            record.setActivityId(voteDTO.getActivityId());
            record.setUserId(voteDTO.getUserId());
            record.setCid(cid);
            return record;
        }).toList();


        boolean save = voteRecordService.saveBatch(records);
        return Result.ok(save);
    }
}
