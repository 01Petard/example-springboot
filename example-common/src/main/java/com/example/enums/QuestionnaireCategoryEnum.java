package com.example.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import top.continew.starter.core.enums.BaseEnum;

/**
 * 问卷类别枚举
 * 用于标识问卷是机构问卷还是标准问卷
 *
 * @author hzx
 * @since 2025/01/XX
 */
@Getter
@RequiredArgsConstructor
public enum QuestionnaireCategoryEnum implements BaseEnum<String> {
    /**
     * 机构问卷
     */
    ORG("org", "机构问卷"),

    /**
     * 标准问卷
     */
    STANDARD("standard", "标准问卷");

    private final String value;
    private final String description;
}

