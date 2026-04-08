package com.valerie.voteproject.controller;

import com.valerie.voteproject.Result;
import com.valerie.voteproject.domain.entity.User;
import com.valerie.voteproject.domain.response.UserResp;
import com.valerie.voteproject.service.UserService;
import com.valerie.voteproject.util.JwtUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.apache.commons.lang3.Validate;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 用户 前端控制器
 * </p>
 *
 * @author Valerie
 * @since 2026-3-22
 */
@RestController
@Tag(name = "用户接口")
@RequestMapping("/sysUser")
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private JwtUtils jwtUtils;
    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;


    @Operation(summary = "注册用户")
    @PostMapping("/register")
    public Result<UserResp> register(@Valid @RequestBody User user) {
        try {
            Validate.notNull(user.getUserName(), "用户名不能为空");
            Validate.notNull(user.getUserTel(), "联系电话不能为空");
            Validate.notNull(user.getUserPassword(), "密码不能为空");

            String rawPassword  = user.getUserPassword();
            String encodedPassword = bCryptPasswordEncoder.encode(rawPassword);
            user.setUserPassword(encodedPassword);

            UserResp userResp = new UserResp();
            String portrait = "https://c-ssl.dtstatic.com/uploads/item/202004/14/20200414210134_qbeyi.thumb.400_0.jpg";
            user.setPortrait(portrait);
            user.setUserAccount(user.getUserTel());
            userService.insert(user);
            BeanUtils.copyProperties(user, userResp);
            String token = jwtUtils.getToken(user.getUserName(), user.getUserId());
            userResp.setToken(token);
            return Result.ok(userResp);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.fail("注册失败：" + e.getMessage());
        }
    }

    @Operation(summary = "用户登录")
    @PostMapping("/login")
    public Result<Boolean> login(String userAccount, String userPassword ) {
        Validate.notNull(userAccount, "用户名不能为空");
        Validate.notNull(userPassword, "密码不能为空");

        User exsit = userService.lambdaQuery()
                .eq(User::getUserAccount, userAccount)
                .eq(User::getUserStatus, 1)
                .one();
        if (exsit == null) {
            return Result.fail("用户不存在,请前往注册");
        }

        boolean matches = bCryptPasswordEncoder.matches(userPassword, exsit.getUserPassword());
        if (!matches) {
            return Result.fail("密码错误");
        }
        UserResp userResp = new UserResp();
        BeanUtils.copyProperties(exsit, userResp);
        String token = jwtUtils.getToken(exsit.getUserAccount(), exsit.getUserId());
        userResp.setToken(token);
        return Result.ok(true);
    }
}
