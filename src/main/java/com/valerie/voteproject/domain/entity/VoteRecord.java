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
 * 投票记录表
 * </p>
 *
 * @author Valerie
 * @since 2026-3-22
 */
@Getter
@Setter
@TableName("sys_vote_record")
@Schema(name = "VoteRecord对象", description = "投票记录表")
public class VoteRecord implements Serializable,Cloneable{

    private static final long serialVersionUID = 1L;

    @Schema(description = "记录Id")
    @TableId(value = "VR_ID", type = IdType.AUTO)
    private Integer vrId;

    @Schema(description = "用户Id")
    private Integer userId;

    @Schema(description = "活动Id")
    private Integer activityId;

    @Schema(description = "候选编号")
    private Integer cid;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdTime;

    @Schema(description = "更新时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedTime;

}
