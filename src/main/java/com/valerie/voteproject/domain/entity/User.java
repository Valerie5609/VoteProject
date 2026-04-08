package com.valerie.voteproject.domain.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * <p>
 * 用户
 * </p>
 *
 * @author Valerie
 * @since 2026-3-22
 */
@Getter
@Setter
@TableName("sys_user")
@Schema(name = "User对象", description = "用户")
public class User implements Serializable,Cloneable{
    @Schema(description = "id")
    @TableId(value = "USER_ID", type = IdType.AUTO)
    private Integer userId;

    @Schema(description = "用户类型:1普通管理员 2普通用户")
    private Integer userType;

    @Schema(description = "名称")
    @NotBlank(message = "用户名不能为空")
    @Pattern(regexp = "^[a-zA-Z0-9_]{2,20}$", message = "用户名格式错误：需2-20位，仅含字母、数字、下划线")
    private String userName;

    @Schema(description = "电话")
    @NotBlank(message = "联系电话不能为空")
    @Pattern(regexp = "^1[345789]\\d{9}$", message = "手机号格式错误：请输入11位中国大陆手机号")
    private String userTel;

    @Schema(description = "性别：1 男，2 女，0 未知")
    private Integer userSex;

    @Schema(description = "头像")
    private String portrait;

    @Schema(description = "加密密码")
    private String openid;

    @Schema(description = "状态：1 可用，0冻结")
    private Integer userStatus;

    @Schema(description = "是否删除 0正常 1删除")
    @TableLogic
    private Integer isDelete;

    @Schema(description = "账号(登录用)")
    private String userAccount;

    @Schema(description = "密码")
    @NotBlank(message = "密码不能为空")
    @Pattern(regexp = "^(?=.*[a-zA-Z])(?=.*\\d).{8,20}$", message = "密码格式错误：需8-20位，至少包含字母+数字")
    private String userPassword;

    @Schema(description = "邮箱")
    @NotBlank(message = "邮箱不能为空")
    @Email(message = "邮箱格式错误：请输入有效的邮箱地址")
    private String email;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdTime;

    @Schema(description = "更新时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedTime;


}
