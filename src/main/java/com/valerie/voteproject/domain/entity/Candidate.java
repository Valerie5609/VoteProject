package com.valerie.voteproject.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * <p>
 * 候选人表
 * </p>
 *
 * @author Valerie
 * @since 2026-3-22
 */
@Getter
@Setter
@TableName("SYS_CANDIDATE")
@Schema(name = "Candidate对象", description = "候选人表")
public class Candidate implements Serializable,Cloneable{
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
    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdTime;
    @Schema(description = "更新时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedTime;
}
