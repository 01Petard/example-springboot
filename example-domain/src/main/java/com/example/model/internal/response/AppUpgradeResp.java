package com.example.model.internal.response;

import com.example.model.internal.dto.AppVersionDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * app版本升级 响应
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/12
 */
@Data
@Builder
public class AppUpgradeResp implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "是否强制升级", example = "true")
    private Boolean forceUpdate;

    @Schema(description = "app版本更新信息")
    private AppVersionDto appVersion;

}
