package com.example.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import top.continew.starter.core.enums.BaseEnum;

/**
 * 计费大类枚举
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/05/08
 */
@Getter
@AllArgsConstructor
public enum BillingCategoryEnum implements BaseEnum<String> {
    /**
     * 计次
     */
    COUNT_BASED("count-based", "计次"),
    /**
     * 检测码启动
     */
    TIME_BASED("time-based", "计时"),
    /**
     * 后付费
     */
    PAY_AFTER_USE("pay-after-use", "后付费"),
    ;

    private final String value;
    private final String description;
}
