package com.example.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import top.continew.starter.core.enums.BaseEnum;

/**
 * HRV五项分数的枚举
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/12/08
 */
@Getter
@RequiredArgsConstructor
public enum HrvScoreCategoryEnum implements BaseEnum<String> {
    STRESS_RESISTANCE(
            "stressResistance",
            "抗压能力",
            IndicatorTypeEnum.POSITIVE,
            0,
            100,
            null
    ),
    PHYSICAL_PRESSURE(
            "physicalPressure",
            "身体压力",
            IndicatorTypeEnum.NEGATIVE,
            0,
            100,
            null
    ),
    MENTAL_PRESSURE(
            "mentalPressure",
            "心理压力",
            IndicatorTypeEnum.NEGATIVE,
            0,
            100,
            null
    ),
    BALANCE(
            "balance",
            "自主平衡能力",
            IndicatorTypeEnum.CENTERED,
            0,
            100,
            50
    ),
    ACTIVITY(
            "activity",
            "自主神经活性",
            IndicatorTypeEnum.CENTERED,
            0,
            100,
            50
    );

    private final String value;
    private final String description;
    private final IndicatorTypeEnum indicatorType;
    private final Integer low;
    private final Integer high;
    private final Integer target;

    public static HrvScoreCategoryEnum getHrvScoreCategory(String value) {
        for (HrvScoreCategoryEnum hrvScoreCategoryEnum : HrvScoreCategoryEnum.values()) {
            if (hrvScoreCategoryEnum.getValue().equals(value)) {
                return hrvScoreCategoryEnum;
            }
        }
        return null;
    }
}
