package com.example.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import top.continew.starter.core.enums.BaseEnum;

import java.time.Duration;

/**
 * 指令类型枚举
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/06
 */
@Getter
@AllArgsConstructor
public enum InstructionTypeEnum implements BaseEnum<String> {
    REBOOT("reboot", "重启", Duration.ofSeconds(30)),
    UPGRADE("upgrade", "升级", Duration.ofMinutes(1)),
    START_UP_DETECTION("startUpDetection", "启动检测", Duration.ofMinutes(1)),
    SHOW_MESSAGE("showMessage", "系统消息", Duration.ofSeconds(30));

    private final String value;
    private final String description;
    private final Duration validDuration;
}
