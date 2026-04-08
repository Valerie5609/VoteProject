package com.valerie.voteproject.domain.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * @author Valerie
 * @date 2026/4/7 -20:24
 */
@Data
public class VoteDTO {
    private Integer activityId;
    private Integer userId;
    private List<Integer> cids; // 关键：多个候选人
}
