package com.example.model.internal.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * @author zexiao.huang
 * @since 2026/3/21 21:30
 */
@Data
@Builder
@Schema(description = "登录响应")
public class LoginResp {

    @Schema(description = "token")
    private String token;

    @Schema(description = "用户ID")
    private Object loginId;
}
