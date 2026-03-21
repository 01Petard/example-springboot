package com.example.model.internal.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * @author zexiao.huang
 * @since 2026/3/21 21:30
 */
@Data
@Schema(description = "登录请求")
public class LoginReq {

    @NotNull(message = "用户名不能为空")
    @Schema(description = "用户名")
    private String username;

    @NotNull(message = "密码不能为空")
    @Schema(description = "密码")
    private String password;
}
