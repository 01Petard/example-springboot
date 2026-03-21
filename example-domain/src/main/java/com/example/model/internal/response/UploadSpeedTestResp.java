package com.example.model.internal.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.math.BigDecimal;

/**
 * 上传速率测试响应
 *
 * @author zexiao.huang
 * @since 2026/3/21 17:39
 */
@Builder
public class UploadSpeedTestResp {

    @Schema(description = "文件大小（字节）")
    private Long fileSizeBytes;

    @Schema(description = "文件大小（MB）")
    private BigDecimal fileSizeMB;

    @Schema(description = "上传耗时（毫秒）")
    private Long uploadTimeMs;

    @Schema(description = "上传速率（字节/秒）")
    private Long uploadSpeedBytesPerSecond;

    @Schema(description = "上传速率（MB/秒）")
    private BigDecimal uploadSpeedMBPerSecond;

    @Schema(description = "上传速率（Mbps）")
    private BigDecimal uploadSpeedMbps;

    @Schema(description = "测试时间戳")
    private Long timestamp;

    @Schema(description = "客户端IP")
    private String clientIp;

    @Schema(description = "用户代理")
    private String userAgent;
}