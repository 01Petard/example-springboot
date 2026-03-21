package com.example.model.internal.request;

import com.example.enums.StartUpModeEnum;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 开始检测的基类
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/01
 */
@Data
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "startUpMode", visible = true)
@JsonSubTypes({@JsonSubTypes.Type(value = StartDetectionByQrcodeReq.class, name = "qrcode-wechat"),
        @JsonSubTypes.Type(value = StartDetectionByAccessCodeReq.class, name = "access-code"),
        @JsonSubTypes.Type(value = StartDetectionByManualReq.class, name = "manual-entry")})
@Schema(description = "开始检测的基类参数")
public class StartDetectionReq implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 启动模式
     */
    @Schema(description = "启动模式", example = "qrcode-wechat")
    @NotNull(message = "启动模式非法")
    private StartUpModeEnum startUpMode;
}
