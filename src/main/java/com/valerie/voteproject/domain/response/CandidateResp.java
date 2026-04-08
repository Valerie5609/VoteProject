package com.valerie.voteproject.domain.response;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * @author Valerie
 * @date 2026/4/7 -18:29
 */
@Getter
@Setter
public class CandidateResp {
    @Schema(description = "编号")
    @TableId(value = "CID", type = IdType.AUTO)
    private Integer cid;
    @Schema(description = "用户ID")
    private Integer userId;
    @Schema(description = "管理员ID")
    private Integer adminId;
    @Schema(description = "活动ID")
    private Integer activityId;
    @Schema(description = "候选人名称")
    private String candidateName;
    @Schema(description = "候选人介绍")
    private String candidateInfo;
    @Schema(description = "得票数")
    private Integer voteCount;
    @Schema(description = "排名")
    private Integer rank;
    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdTime;
    @Schema(description = "更新时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedTime;
}
