package com.example.context;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * 通用参数上下文
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/05
 */
@Data
@NoArgsConstructor
public class CommonParametersContext implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "设备SN")
    private String deviceSn;

    @Schema(description = "app版本号")
    private String appVersion;

    @Schema(description = "前端版本号")
    private String frontendVersion;

    @Schema(description = "rom版本号")
    private String romVersion;

    @Schema(description = "设备型号")
    private String deviceMode;

    @Schema(description = "请求来源的客户端编号")
    private String clientNo;

    @Schema(description = "验证信息")
    private String authorization;

    @Schema(description = "预期语言")
    private String language;

    @Schema(description = "客户端来源ip")
    private String clientIp;

    @Schema(description = "系统追踪ID")
    private String traceId;

    @Schema(description = "请求地址")
    private String requestUri;

    @Schema(description = "请求方式")
    private String requestMethod;
}
