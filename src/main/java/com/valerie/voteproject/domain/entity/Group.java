package com.valerie.voteproject.domain.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * <p>
 * 分组表
 * </p>
 *
 * @author Valerie
 * @since 2026-3-22
 */
@Getter
@Setter
@TableName("sys_group")
@Schema(name = "Group对象", description = "分组表")
public class Group implements Serializable,Cloneable{

    private static final long serialVersionUID = 1L;

    @Schema(description = "分组Id")
    @TableId(value = "GP_ID", type = IdType.AUTO)
    private Integer gpId;

    @Schema(description = "活动Id")
    private Integer activityId;

    @Schema(description = "用户Id")
    private Integer userId;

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
