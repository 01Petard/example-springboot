package com.example.enums;

import lombok.Getter;

/**
 * Demo class
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/12/05
 */
@Getter
public enum IndicatorTypeEnum {
    /**
     * 越大越好
     */
    POSITIVE,
    /**
     * 越小越好
     */
    NEGATIVE,
    /**
     * 越接近 target 越好
     */
    CENTERED
}
