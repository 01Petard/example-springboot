package com.example.model.internal.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * app版本
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/12
 */
@Data
public class AppVersionDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "安装版本")
    private String version;

    @Schema(description = "安装包下载地址")
    private String url;

    @Schema(description = "安装数字版本")
    private Integer numericVersion;

    @Schema(description = "apk数据签名")
    private String digitalSignature;

    @Schema(description = "版本介绍")
    private String introduce;

    @Schema(description = "安装包大小")
    private Long appSize;

    @Schema(description = "是否是稳定版")
    private Boolean isStable;

    @Schema(description = "是否是强制版")
    private Boolean isForce;
}
