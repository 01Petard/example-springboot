package com.example.model.internal.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 评估状态响应
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/06
 */
@Data
@Builder
@Schema(description = "评估状态响应")
public class AssessmentStatusResp implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "评估编号", example = "cf4664d760d244e58c63a076699e3883")
    private String assessmentNo;

    @Schema(description = "评估状态", example = "DONE")
    private String status;
}
