package com.example.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import top.continew.starter.core.enums.BaseEnum;

/**
 * 标准权重问卷维度枚举
 *
 * @author hzx
 * @since 2025/12/30
 */
@Getter
@RequiredArgsConstructor
public enum StandardQuestionnaireMetricEnum implements BaseEnum<String> {
    /**
     * 抗压能力（心理韧性）
     * 使用符合程度选项：完全不符合 / 比较不符合 / 比较符合 / 非常符合
     */
    STRESS_RESISTANCE(
            "stressResistance",
            "抗压能力",
            QuestionnaireOptionTypeEnum.AGREEMENT
    ),
    
    /**
     * 身体压力
     * 使用频率选项：从未 / 偶尔 / 一半以上时间 / 几乎每天
     */
    PHYSICAL_PRESSURE(
            "physicalPressure",
            "身体压力",
            QuestionnaireOptionTypeEnum.FREQUENCY
    ),
    
    /**
     * 心理压力
     * 使用频率选项：从未 / 偶尔 / 一半以上时间 / 几乎每天
     */
    MENTAL_PRESSURE(
            "mentalPressure",
            "心理压力",
            QuestionnaireOptionTypeEnum.FREQUENCY);

    private final String value;
    private final String description;
    private final QuestionnaireOptionTypeEnum optionType;
}

