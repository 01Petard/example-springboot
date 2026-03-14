package com.example.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import top.continew.starter.core.enums.BaseEnum;

/**
 * 问卷选项类型枚举
 * <p>
 * 标准问卷有两种选项类型，虽然得分映射相同，但描述不同
 * </p>
 *
 * @author hzx
 * @since 2025/12/30
 */
@Getter
@RequiredArgsConstructor
public enum QuestionnaireOptionTypeEnum implements BaseEnum<String> {
    /**
     * 类型1：符合程度选项（用于抗压能力）
     * 中文：完全不符合 / 比较不符合 / 比较符合 / 非常符合
     * 英文：Completely disagree / Mostly disagree / Mostly agree / Completely agree
     */
    AGREEMENT("agreement", "符合程度选项"),

    /**
     * 类型2：频率选项（用于身体压力、心理压力）
     * 中文：从未 / 偶尔 / 一半以上时间 / 几乎每天
     * 英文：Never / Occasionally / More than half of the time / Almost every day
     */
    FREQUENCY("frequency", "频率选项");

    private final String value;
    private final String description;

    @Override
    public String getColor() {
        return BaseEnum.super.getColor();
    }
}

