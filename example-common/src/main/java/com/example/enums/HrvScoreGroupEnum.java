package com.example.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import top.continew.starter.core.enums.BaseEnum;

import java.util.List;

/**
 * hrv分值类指标分组
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/08/13
 */
@Getter
@RequiredArgsConstructor
public enum HrvScoreGroupEnum implements BaseEnum<String> {

    ANTI_PRESSURE(
            "anti-pressure-ability",
            "hrv.group.anti-pressure-ability",
            List.of("stressResistance")
    ),
    STRESS_STATE(
            "stress-state",
            "hrv.group.stress-state",
            List.of("physicalPressure", "mentalPressure")
    ),
    AUTONOMIC_NERVOUS_SYSTEM(
            "autonomic-nervous-system",
            "hrv.group.autonomic-nervous-system",
            List.of("balance", "activity")
    );

    private final String value;
    private final String description;
    private final List<String> items;
}
