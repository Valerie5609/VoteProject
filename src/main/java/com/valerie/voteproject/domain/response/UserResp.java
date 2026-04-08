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
 * @date 2026/3/23 -16:36
 */
@Getter
@Setter
public class UserResp {
    @Schema(description = "id")
    @TableId(value = "USER_ID", type = IdType.AUTO)
    private Integer userId;

    @Schema(description = "用户类型:1超级管理员 2普通管理员 3普通用户")
    private Integer userType;

    @Schema(description = "名称")
    private String userName;

    @Schema(description = "电话")
    private String userTel;

    @Schema(description = "性别：1 男，2 女，0 未知")
    private Integer userSex;

    @Schema(description = "头像")
    private String portrait;

    @Schema(description = "加密密码")
    private String openid;

    @Schema(description = "token")
    private String token;

    @Schema(description = "状态：1 可用，0冻结")
    private Integer userStatus;

    @Schema(description = "是否删除 0正常 1删除")
    @TableLogic
    private Integer isDelete;

    @Schema(description = "账号(登录用)")
    private String userAccount;

    @Schema(description = "密码")
    private String userPassword;

    @Schema(description = "邮箱")
    private String email;

    @Schema(description = "用户类型:1学生 2员工")
    private Integer roleType;

    @Schema(description = "学校/企业")
    private String organization;

    @Schema(description = "班级/部门")
    private String userGroup;

    @Schema(description = "微信昵称")
    private String wechatName;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdTime;

    @Schema(description = "更新时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedTime;
}
