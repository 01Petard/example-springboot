package com.example.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import top.continew.starter.core.enums.BaseEnum;

/**
 * 指标的数据来源
 *
 * @author huangzexiao
 * @since 2025/10/21
 */
@Getter
@AllArgsConstructor
public enum DataSourceEnum implements BaseEnum<String> {
    UNKNOWN("unknown", "未知"),
    BATCH_UPLOAD("batch_upload", "来自批量上传"),
    PPG("ppg", "指夹"),
    RPPG("rppg", "远程光体积变化描记图法"),
    RF("rf", "毫米波雷达");

    private final String value;
    private final String description;
}
