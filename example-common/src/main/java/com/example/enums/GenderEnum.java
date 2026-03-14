package com.example.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import top.continew.starter.core.enums.BaseEnum;

/**
 * 性别枚举
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/01
 */
@Getter
@RequiredArgsConstructor
public enum GenderEnum implements BaseEnum<String> {
    /**
     * 未知
     */
    UNKNOWN("unknown", "未知", 0, "", ""),

    /**
     * 男
     */
    MALE("male", "男", 1, "system.male.title", "https://ada-res.airdoc.com/resources/tsc/mpd-avatar-male.webp"),

    /**
     * 女
     */
    FEMALE("female", "女", 2, "system.female.title", "https://ada-res.airdoc.com/resources/tsc/mpd-avatar-female.webp"),
    ;

    private final String value;
    private final String description;
    private final Integer panguGender;
    private final String title;
    private final String avatar;

    public static GenderEnum getGender(String value) {
        for (GenderEnum genderEnum : GenderEnum.values()) {
            if (genderEnum.getValue().equals(value)) {
                return genderEnum;
            }
        }
        return null;
    }

    public static GenderEnum getGenderByPangu(Integer panguGender) {
        for (GenderEnum genderEnum : GenderEnum.values()) {
            if (genderEnum.getPanguGender().equals(panguGender)) {
                return genderEnum;
            }
        }
        return GenderEnum.UNKNOWN;
    }
}
