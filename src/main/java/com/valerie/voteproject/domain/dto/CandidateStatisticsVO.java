package com.valerie.voteproject.domain.dto;

import com.valerie.voteproject.domain.response.CandidateResp;
import lombok.Data;

import java.util.List;

/**
 * @author Valerie
 * @date 2026/4/7 -21:22
 */

@Data
public class CandidateStatisticsVO {
    private Integer totalVoterNum;    // 总投票人数（所有合法用户）
    private Integer votedNum;        // 已投票人数
    private Integer notVotedNum;     // 未投票人数 = 总人数 - 已投人数
    // 候选人列表（带排名+得票）
    private List<CandidateResp> candidateList;
}
