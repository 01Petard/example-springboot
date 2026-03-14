package com.example.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import top.continew.starter.core.enums.BaseEnum;

/**
 * 计费模式 (原始来源眼底系统)
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/08
 */
@Getter
@RequiredArgsConstructor
public enum BillingModeEnum implements BaseEnum<Integer> {
    /**
     * 预付计次（按机构）
     */
    PREPAID_BY_ORG(0, "预付计次（按机构）", BillingCategoryEnum.COUNT_BASED),
    /**
     * 预付计次（按机构）
     */
    PREPAID_BY_USER(10, "预付计次（按账号）", BillingCategoryEnum.COUNT_BASED),
    /**
     * 按月计费
     */
    MONTHLY_PACKAGE(20, "包月", BillingCategoryEnum.TIME_BASED),
    /**
     * 使用后结算
     */
    PAY_AFTER_USE(30, "使用后结算", BillingCategoryEnum.PAY_AFTER_USE);

    private final Integer value;
    private final String description;
    private final BillingCategoryEnum billingCategoryEnum;

    public static BillingModeEnum getBillingMode(Integer value) {
        for (BillingModeEnum billingModeEnum : BillingModeEnum.values()) {
            if (billingModeEnum.getValue().equals(value)) {
                return billingModeEnum;
            }
        }
        return null;
    }
}
