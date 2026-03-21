package com.example.model.internal.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * 下发升级指令参数
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/05/26
 */
@Data
@Schema(description = "下发自定义APP升级指令")
public class IssueAppUpgradeReq implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "APP升级ID")
    private Long appUpgradeId;

    @Schema(description = "前端升级ID")
    private Long frontendUpgradeId;

    @Schema(description = "设备SN列表")
    @NotNull(message = "设备SN列表不能为空")
    private List<String> deviceSnList;
}
