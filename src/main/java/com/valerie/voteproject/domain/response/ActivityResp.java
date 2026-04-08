package com.valerie.voteproject.domain.response;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * @author Valerie
 * @date 2026/4/7 -16:45
 */
@Getter
@Setter
public class ActivityResp {
    @Schema(description = "活动Id")
    @TableId(value = "ACTIVITY_ID", type = IdType.AUTO)
    private Integer activityId;

    @Schema(description = "活动编号")
    private String activityCode;

    @Schema(description = "活动名称")
    private String activityName;

    @Schema(description = "活动图片")
    private String activityUrl;

    @Schema(description = "活动人数")
    private Integer activityNum;

    @Schema(description = "报名人数")
    private Integer applicantsNum;

    @Schema(description = "每人总票数")
    private Integer userNum;

    @Schema(description = "开始时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;

    @Schema(description = "管理员ID")
    private Integer userId;

    @Schema(description = "状态 0草稿 1待发布 2进行中 3已结束")
    private Integer activityStatus;

    @Schema(description = "活动描述")
    private String activityInfo;

    @Schema(description = "否删除 0正常 1删除")
    @TableLogic
    private Integer isDelete;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdTime;

    @Schema(description = "更新时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedTime;
}
