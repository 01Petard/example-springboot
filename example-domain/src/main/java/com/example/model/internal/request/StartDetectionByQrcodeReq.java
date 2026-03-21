package com.example.model.internal.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;

/**
 * 二维码启动检测参数
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/01
 */
@Data
@Schema(description = "二维码启动检测参数")
public class StartDetectionByQrcodeReq extends StartDetectionReq {

    @Serial
    private static final long serialVersionUID = 1L;
}
