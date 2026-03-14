package com.example.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import top.continew.starter.core.enums.BaseEnum;

/**
 * 设备禁用枚举
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/05/20
 */
@Getter
@RequiredArgsConstructor
public enum DeviceDisabledEnum implements BaseEnum<String> {
    /**
     * 设备过期
     */
    EXPIRY("expiry", "device.disabled.expiry"),
    /**
     * 设备次数耗尽
     */
    RUN_OUT("runOut", "device.disabled.runOut"),
    /**
     * 设备未绑定机构
     */
    NOT_BOUND("notBound", "device.disabled.notBound");

    private final String value;
    private final String description;

    /**
     * 分析获取设备的禁用类型
     *
     * @param isExpired  是否过期
     * @param isRunOut   是否次数耗尽
     * @param isNotBound 是否未绑定机构
     * @return 禁用类型枚举
     */
    public static DeviceDisabledEnum analyseDeviceDisabledEnum(boolean isExpired, boolean isRunOut, boolean isNotBound) {
        if (isExpired) return DeviceDisabledEnum.EXPIRY;
        if (isRunOut) return DeviceDisabledEnum.RUN_OUT;
        if (isNotBound) return DeviceDisabledEnum.NOT_BOUND;
        return null;
    }
}
