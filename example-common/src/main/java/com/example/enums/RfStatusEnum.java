package com.example.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import top.continew.starter.core.enums.BaseEnum;

/**
 * 毫米波设备在线状态
 *
 * @author zexiao.huang
 * @since 2025/11/6 21:19
 */
@Getter
@RequiredArgsConstructor
public enum RfStatusEnum implements BaseEnum<String> {

    /**
     * 离线
     */
    OFFLINE("OFFLINE", "离线"),

    /**
     * 在线
     */
    ONLINE("ONLINE", "在线"),

    /**
     * 异常
     */
    UNKNOWN("UNKNOWN", "异常"),
    ;

    private final String value;
    private final String description;
}
