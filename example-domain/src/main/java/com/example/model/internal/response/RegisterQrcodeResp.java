package com.example.model.internal.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 检测二维码响应
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/01
 */
@Data
@Builder
@Schema(description = "检测二维码响应")
public class RegisterQrcodeResp implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 筛查注册二维码url
     */
    @Schema(description = "筛查注册二维码url", example = "https://mp.weixin.qq.com/cgi-bin/showqrcode?ticket=gQEP8TwAAAAAAAAAAS5odHRwOi8vd2VpeGluLnFxLmNvbS9xLzAyU0pRenc4d0ZmRkcxMDAwMDAwN2gAAgTiq3ZgAwQAAAAA")
    private String registerQrcodeUrl;

    /**
     * 二维码流水号
     */
    @Schema(description = "二维码流水号 单个二维码的唯一标识", example = "e5ac8762-105d-f5ed-47fe-b14904dac900")
    private String serialNumber;

    /**
     * 二维码有效期 单位秒
     */
    @Schema(description = "二维码有效期 单位秒", example = "300")
    private Integer expiresIn;
}
