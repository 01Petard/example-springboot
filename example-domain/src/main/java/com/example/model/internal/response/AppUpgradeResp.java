package com.example.model.internal.response;

import com.example.model.internal.dto.AppVersionDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * app版本升级 响应
 *
 * @author zexiao.huang
 * @since 2025/04/12
 */
@Data
@Builder
public class AppUpgradeResp {

    @Schema(description = "是否强制升级", example = "true")
    private Boolean forceUpdate;

    @Schema(description = "app版本更新信息")
    private AppVersionDto appVersion;

}
