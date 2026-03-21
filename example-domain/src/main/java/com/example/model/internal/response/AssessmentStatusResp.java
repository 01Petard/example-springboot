package com.example.model.internal.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * 评估状态响应
 *
 * @author zexiao.huang
 * @since 2025/04/06
 */
@Data
@Builder
@Schema(description = "评估状态响应")
public class AssessmentStatusResp {

    @Schema(description = "评估编号", example = "cf4664d760d244e58c63a076699e3883")
    private String assessmentNo;

    @Schema(description = "评估状态", example = "DONE")
    private String status;
}
