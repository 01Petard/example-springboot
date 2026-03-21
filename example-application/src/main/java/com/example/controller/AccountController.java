package com.example.controller;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.text.CharSequenceUtil;
import com.example.context.UserContext;
import com.example.context.UserContextHolder;
import com.example.enums.GenderEnum;
import com.example.model.internal.response.UserInfoResp;
import com.example.utils.BizUtils;
import com.example.utils.LocaleMessageUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.continew.starter.log.annotation.Log;

/**
 * 账号
 *
 * @author zhaoweikang0818@airdoc.com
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


    @Operation(summary = "登出", description = "注销用户的当前登录")
    @Parameter(name = "Authorization", description = "令牌", required = true, example = "Bearer xxxx-xxxx-xxxx-xxxx", in = ParameterIn.HEADER)
    @PostMapping("/logout")
    public Object logout() {
        Object loginId = StpUtil.getLoginId();
        StpUtil.logout();
        return loginId;
    }

    @Operation(summary = "获取用户信息", description = "获取登录用户信息")
    @GetMapping("/info")
    public UserInfoResp info() {
        UserContext userContext = UserContextHolder.getContext();
        log.info("userContext: {}", userContext);

        String surname = BizUtils.getSurname(userContext.getUsername());
        String name = StringUtils.isNotBlank(surname) ? surname : userContext.getUsername();
        GenderEnum genderEnum = GenderEnum.getGender(userContext.getGender());

        return UserInfoResp.builder()
                .id(userContext.getId())
                .accessCode(userContext.getPcode())
                .pCode(userContext.getPcode())
                .gender(userContext.getGender())
                .avatar(genderEnum != null ? genderEnum.getAvatar() : "")
                .phone(CharSequenceUtil.subSuf(userContext.getPhone(), -4))
                .age(userContext.getAge())
                .username(genderEnum != null ? LocaleMessageUtils.getMessage(genderEnum.getTitle(), name) : name)
                .build();
    }
}
