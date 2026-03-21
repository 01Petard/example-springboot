package com.example.controller;

import cn.dev33.satoken.annotation.SaIgnore;
import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.example.context.UserContext;
import com.example.context.UserContextHolder;
import com.example.model.internal.entity.UserDO;
import com.example.model.internal.request.LoginReq;
import com.example.model.internal.response.LoginResp;
import com.example.model.internal.response.UserInfoResp;
import com.example.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import top.continew.starter.log.annotation.Log;
import top.continew.starter.web.model.R;

import java.util.Objects;

/**
 * 账号 API
 *
 * @author zexiao.huang
 * @since 2025/04/01
 */
@Tag(name = "账号 API")
@Log(module = "账号")
@Slf4j
@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/account")
public class AccountController {

    private final UserService userService;

    @SaIgnore
    @Operation(summary = "登录", description = "用户登录")
    @PostMapping("/login")
    public R login(@Valid @RequestBody LoginReq req) {
        UserDO user = userService.getOne(
                Wrappers.lambdaQuery(UserDO.class)
                        .eq(UserDO::getUsername, req.getUsername())
        );
        if (user == null) {
            return R.fail(String.valueOf(HttpStatus.NOT_FOUND.value()), "用户名或密码不能为空");
        }
        if (!Objects.equals(req.getPassword(), user.getPassword())) {
            return R.fail(String.valueOf(HttpStatus.UNAUTHORIZED.value()), "密码错误，请重试！");
        }
        StpUtil.login(user.getId());
        UserContext userContext = new UserContext();
        userContext.setId(user.getId());
        userContext.setUsername(user.getUsername());
        userContext.setNickname(user.getNickname());
        userContext.setGender(String.valueOf(user.getGender()));
        userContext.setPhone(user.getPhone());
        userContext.setAvatar(user.getAvatar());
        UserContextHolder.setContext(userContext);
        return R.ok(LoginResp.builder()
                .token(StpUtil.getTokenValue())
                .loginId(user.getId())
                .build());
    }


    @Operation(summary = "登出", description = "注销用户的当前登录")
    @Parameter(name = "Authorization", description = "令牌", required = true, example = "Bearer xxxx-xxxx", in = ParameterIn.HEADER)
    @PostMapping("/logout")
    public R logout() {
        if (!StpUtil.isLogin()) {
            return R.fail(String.valueOf(HttpStatus.UNAUTHORIZED.value()), "当前未登录");
        }
        StpUtil.logout();
        return R.ok();
    }

    @Operation(summary = "获取用户信息", description = "获取用户信息")
    @GetMapping("/info")
    public UserInfoResp info() {
        UserContext userContext = UserContextHolder.getContext();
        if (userContext == null) {
            log.warn("用户上下文信息为空");
            return null;
        }
//        String surname = BizUtils.getSurname(userContext.getUsername());
//        String name = StringUtils.isNotBlank(surname) ? surname : userContext.getUsername();
//        GenderEnum genderEnum = GenderEnum.getGender(userContext.getGender());
        return UserInfoResp.builder()
                .id(userContext.getId())
                .username(userContext.getUsername())
                .gender(userContext.getGender())
                .avatar(userContext.getAvatar())
                .phone(userContext.getPhone())
                .age(userContext.getAge())
                .build();
    }

}
