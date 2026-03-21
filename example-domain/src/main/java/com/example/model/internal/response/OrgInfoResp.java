package com.example.model.internal.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 机构信息
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/05
 */
@Data
@Schema(description = "机构信息响应")
public class OrgInfoResp implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 机构名称
     */
    @Schema(description = "机构名称")
    private String name;

    /**
     * 机构id
     */
    @Schema(description = "机构id", example = "3282")
    private Integer orgId;
}
