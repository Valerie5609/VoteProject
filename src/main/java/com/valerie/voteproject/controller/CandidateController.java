package com.valerie.voteproject.controller;

import com.google.common.collect.Lists;
import com.valerie.voteproject.Result;
import com.valerie.voteproject.domain.dto.CandidateStatisticsVO;
import com.valerie.voteproject.domain.entity.Candidate;
import com.valerie.voteproject.domain.entity.Group;
import com.valerie.voteproject.domain.entity.User;
import com.valerie.voteproject.domain.response.CandidateResp;
import com.valerie.voteproject.mapper.CandidateMapper;
import com.valerie.voteproject.mapper.VoteRecordMapper;
import com.valerie.voteproject.service.ActivityService;
import com.valerie.voteproject.service.CandidateService;
import com.valerie.voteproject.service.GroupService;
import com.valerie.voteproject.service.UserService;
import com.valerie.voteproject.util.constant.UserType;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.commons.lang3.Validate;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 候选人表 前端控制器
 * </p>
 *
 * @author Valerie
 * @since 2026-3-22
 */
@RestController
@Tag(name = "候选人接口")
@RequestMapping("/sysCandidate")
public class CandidateController {
    @Autowired
    private UserService userService;
    @Autowired
    private CandidateService candidateService;
    @Autowired
    private GroupService groupService;
    @Autowired
    private CandidateMapper candidateMapper;
    @Autowired
    private VoteRecordMapper voteRecordMapper;

    @Operation(summary  = "新增数据")
    @PostMapping
    public Result<Candidate> add(Candidate candidate){
        //参数校验
        Validate.notNull(candidate.getAdminId(),"adminId不能为空");
        User user = userService.lambdaQuery()
                .eq(User::getUserId, candidate.getAdminId())
                .eq(User::getUserStatus,1)
                .eq(User::getUserType, UserType.MANAGER.getTypeId())
                .one();
        Group group = groupService.lambdaQuery()
                .eq(Group::getActivityId, candidate.getActivityId())
                .eq(Group::getUserId, candidate.getUserId())
                .eq(Group::getIsDelete, 0)
                .one();

        if(Objects.isNull(group)){
            return Result.fail("该用户不存在,请重新选择用户");
        }

        if (Objects.isNull(user)){
            return Result.fail("该管理员无权限！无法完成该操作！");
        }
        candidateService.save(candidate);
        return Result.ok(candidate);
    }

    /*@Operation(summary = "查询数据")
    @GetMapping("/getCandidate")
    public Result<List<CandidateResp>> getCandidate(Integer activityId){
        Validate.notNull(activityId,"活动Id不能为空");

        ArrayList<CandidateResp>  candidateResps= Lists.newArrayList();

        List<Candidate> list = candidateService.lambdaQuery()
                .eq(Candidate::getActivityId, activityId)
                .list();

        if (CollectionUtils.isEmpty(list)){
            return Result.ok(candidateResps);
        }

        for (Candidate candis : list) {
            CandidateResp candidateResp = new CandidateResp();
            BeanUtils.copyProperties(candis,candidateResp);

            User user = userService.lambdaQuery()
                    .eq(User::getUserId, candis.getUserId())
                    .eq(User::getUserStatus, 1)
                    .eq(User::getUserType, UserType.USER.getTypeId())
                    .one();
            String userName = user.getUserName();
            candidateResp.setCandidateName(userName);
            candidateResp.setVoteCount(candidateMapper.getApplicantsNum(activityId,candidateResp.getCid()));
            candidateResps.add(candidateResp);
        }
        return Result.ok(candidateResps);
    }*/

    @Operation(summary = "查询数据（含统计+排名）")
    @GetMapping("/getCandidate")
    public Result<CandidateStatisticsVO> getCandidate(@RequestParam Integer activityId){
        // 1. 参数校验
        Validate.notNull(activityId,"活动Id不能为空");

        // 2. 初始化统计对象
        CandidateStatisticsVO statisticsVO = new CandidateStatisticsVO();
        List<CandidateResp> candidateResps = Lists.newArrayList();

        // ===================== 第一步：查询统计数据 =====================
        // 1. 总投票人数：该活动下的总人数
        Integer totalVoterNum = groupService.lambdaQuery()
                .eq(Group::getActivityId, activityId)
                .count().intValue();

        statisticsVO.setTotalVoterNum(totalVoterNum);

        // 2. 已投票人数：去重查询投票记录中的用户
        Integer votedNum = voteRecordMapper.selectVotedUserCount(activityId);
        statisticsVO.setVotedNum(votedNum == null ? 0 : votedNum);

        // 3. 未投票人数 = 总人数 - 已投人数
        Integer notVotedNum = totalVoterNum - statisticsVO.getVotedNum();
        statisticsVO.setNotVotedNum(Math.max(notVotedNum, 0)); // 防止负数

        // ===================== 第二步：查询候选人列表 =====================
        List<Candidate> candidateList = candidateService.lambdaQuery()
                .eq(Candidate::getActivityId, activityId)
                .list();
        if (CollectionUtils.isEmpty(candidateList)) {
            statisticsVO.setCandidateList(candidateResps);
            return Result.ok(statisticsVO);
        }

        // ===================== 第三步：批量查询用户（优化N+1查询，性能提升） =====================
        // 提取所有候选人的用户ID
        // 1. 只提取【当前活动ID】下的候选人userId + 自动去重
        Set<Integer> userIds = candidateList.stream()
                .filter(candidate -> candidate.getActivityId().equals(activityId))
                .map(Candidate::getUserId)
                // 收集为Set去重
                .collect(Collectors.toSet());
        // 批量查询用户 → 避免循环查库
        List<User> userList = userService.lambdaQuery()
                .in(User::getUserId, userIds)
                .eq(User::getUserStatus, 1)
                .eq(User::getIsDelete,0)
                .eq(User::getUserType, UserType.USER.getTypeId())
                .list();
        // 转成Map，方便根据userId获取用户名
        //(k1, k2) -> k1 = key 重复时，保留第一个数据，丢弃重复的
        Map<Integer, String> userMap = userList.stream()
                .collect(Collectors.toMap(User::getUserId, User::getUserName, (k1, k2) -> k1));

        // ===================== 第四步：封装候选人数据 + 得票数 =====================
        for (Candidate candidate : candidateList) {
            CandidateResp resp = new CandidateResp();
            BeanUtils.copyProperties(candidate, resp);

            // 设置用户名
            resp.setCandidateName(userMap.getOrDefault(candidate.getUserId(), "未知用户"));
            // 设置得票数（你原有逻辑）
            resp.setVoteCount(candidateMapper.getApplicantsNum(activityId, resp.getCid()));
            candidateResps.add(resp);
        }

        // ===================== 第五步：候选人排名（按得票数降序，同分同排名） =====================
        if (!CollectionUtils.isEmpty(candidateResps)) {
            // 1. 按得票数降序排序
            candidateResps.sort((a, b) -> b.getVoteCount().compareTo(a.getVoteCount()));

            // 2. 设置排名（同分同排名）
            int rank = 1;
            int sameRankCount = 0;
            Integer lastVoteCount = candidateResps.get(0).getVoteCount();

            for (int i = 0; i < candidateResps.size(); i++) {
                CandidateResp resp = candidateResps.get(i);
                if (!resp.getVoteCount().equals(lastVoteCount)) {
                    rank = rank + sameRankCount;
                    sameRankCount = 0;
                    lastVoteCount = resp.getVoteCount();
                }
                resp.setRank(rank);
                sameRankCount++;
            }
        }

        // 封装候选人列表
        statisticsVO.setCandidateList(candidateResps);

        // ===================== 返回最终结果 =====================
        return Result.ok(statisticsVO);
    }
}
