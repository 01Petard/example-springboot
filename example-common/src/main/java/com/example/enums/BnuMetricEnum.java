package com.example.enums;

import lombok.Getter;

/**
 * @author zexiao.huang
 * @since 2025/12/6 13:44
 */
@Getter
public enum BnuMetricEnum {

    PSYCHOLOGICAL_STRESS(
            "psychologicalStress",
            "心理压力指数",
            "psychologicalStressValue",
            "psychologicalStressLevel"
    ),
    DEPRESSIVE_TENDENCY(
            "depressiveTendency",
            "抑郁倾向指数",
            "depressiveTendencyValue",
            "depressiveTendencyLevel"
    ),
    EMOTIONAL_STABILITY(
            "emotionalStability",
            "情绪稳定性指数",
            "emotionalStabilityValue",
            "emotionalStabilityLevel"
    ),
    EXTREME_TENDENCY(
            "extremeTendency",
            "极端倾向指数",
            "extremeTendencyValue",
            "extremeTendencyLevel"
    );

    public final String type;
    public final String label;
    public final String valueKey;
    public final String levelKey;

    BnuMetricEnum(String type, String label, String valueKey, String levelKey) {
        this.type = type;
        this.label = label;
        this.valueKey = valueKey;
        this.levelKey = levelKey;
    }
}