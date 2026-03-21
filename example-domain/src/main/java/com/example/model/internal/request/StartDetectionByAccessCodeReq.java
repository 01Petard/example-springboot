package com.example.model.internal.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.io.Serial;

/**
 * 检测码启动检测参数
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/01
 */
@Data
@Schema(description = "检测码启动检测参数")
public class StartDetectionByAccessCodeReq extends StartDetectionReq {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 检测码
     */
    @Schema(description = "检测码", example = "32819323289")
    @NotBlank(message = "检测码不能为空")
//    @Pattern(regexp = "^[1-9]\\d{4,14}$", message = "检测码必须为非0开头的数字，长度在5到15位之间")
    private String accessCode;
}
