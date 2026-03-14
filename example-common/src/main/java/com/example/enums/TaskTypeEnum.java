package com.example.enums;

import lombok.Getter;

/**
 * 任务类型枚举
 * 用于标识不同类型的异步任务
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/11/04
 */
@Getter
public enum TaskTypeEnum {
    /**
     * 评估任务（兼容现有功能）
     */
    ASSESSMENT,
    
    /**
     * PDF生成任务（未来扩展）
     */
    PDF_GENERATE,
    
    /**
     * 推送报告到第三方（未来扩展）
     */
    PUSH_REPORT,
    
    /**
     * 评估流程任务（未来扩展，支持多步骤pipeline）
     */
    ASSESSMENT_FLOW,
    
    /**
     * 扣费任务（标准化对接）
     */
    DEDUCT_FEE,
    
    /**
     * 推送到微信（标准化对接）
     */
    PUSH_REPORT_WECHAT,
    
    /**
     * Pipeline流程任务（标准化对接）
     */
    PIPELINE;
}

