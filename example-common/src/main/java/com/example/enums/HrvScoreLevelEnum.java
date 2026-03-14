package com.example.enums;

import com.example.utils.LocaleMessageUtils;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import top.continew.starter.core.enums.BaseEnum;

/**
 * hrv分值类级别
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/08/13
 */
@Getter
@RequiredArgsConstructor
public enum HrvScoreLevelEnum implements BaseEnum<String> {

    HIGH("high", "hrv.level.high"),
    NORMAL("normal", "hrv.level.normal"),
    LOW("low", "hrv.level.low"),
    BELOW_AVERAGE("below-average", "hrv.level.below-average"),
    ABOVE_AVERAGE("above-average", "hrv.level.above-average"),
    MODERRATELY_HIGH("moderately-high", "hrv.level.moderately-high"),
    MODERRATELY_LOW("moderately-low", "hrv.level.moderately-low"),
    STRONG("strong", "hrv.level.strong"),
    WEAK("weak", "hrv.level.weak"),
    ;

    private final String value;
    private final String description;

    public static String getScoreLevel(String level, String language) {
        for (HrvScoreLevelEnum hrvScoreLevelEnum : HrvScoreLevelEnum.values()) {
            if (hrvScoreLevelEnum.getValue().equals(level)) {
                return LocaleMessageUtils.getMessage(hrvScoreLevelEnum.getDescription(), language);
            }
        }
        return null;
    }
}
