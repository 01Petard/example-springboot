package com.example.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import top.continew.starter.core.enums.BaseEnum;

/**
 * 评估单状态
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/08/06
 */
@Getter
@AllArgsConstructor
public enum AssessmentStatusEnum implements BaseEnum<String> {
    INIT("INIT", "初始化"),
    DUPLICATE("DUPLICATE", "报告编号已存在"),
    SAVED("SAVED", "数据保存成功"),
    ANALYZED("ANALYZED", "算法分析完成"),
    PUSHED("PUSHED", "推送第三方成功"),
    FAILED("FAILED", "失败");

    private final String value;
    private final String description;
}
