package com.example.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import top.continew.starter.core.enums.BaseEnum;

/**
 * 操作状态枚举
 *
 * @author zhaoweikang
 * @since 2024/05/07 16:34
 */
@Getter
@RequiredArgsConstructor
public enum LogStatusEnum implements BaseEnum<Integer> {

    /**
     * 成功
     */
    SUCCESS(1, "成功"),

    /**
     * 失败
     */
    FAILURE(2, "失败"),
    ;

    private final Integer value;
    private final String description;
}
