package com.example.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import top.continew.starter.core.enums.BaseEnum;

/**
 * 标准权重问卷类型枚举
 *
 * @author hzx
 * @since 2025/12/30
 */
@Getter
@RequiredArgsConstructor
public enum StandardQuestionnaireAgeTypeEnum implements BaseEnum<String> {
    /**
     * 成人问卷（年龄范围：19～120）
     */
    ADULT("adult", "成人问卷", 19, 120),
    
    /**
     * 青少年问卷（年龄范围：0～18）
     */
    TEEN("teen", "青少年问卷", 0, 18);

    private final String value;
    private final String description;
    private final Integer minAge;
    private final Integer maxAge;

    /**
     * 根据年龄获取问卷类型
     *
     * @param age 年龄
     * @return 问卷类型，如果年龄为null或超出范围，默认返回成人问卷
     */
    public static StandardQuestionnaireAgeTypeEnum getByAge(Integer age) {
        if (age == null) {
            // 年龄为空时，默认返回成人问卷
            return ADULT;
        }
        
        // 判断年龄是否在青少年范围内（0～18）
        if (age >= TEEN.getMinAge() && age <= TEEN.getMaxAge()) {
            return TEEN;
        }
        
        // 判断年龄是否在成人范围内（19～120）
        if (age >= ADULT.getMinAge() && age <= ADULT.getMaxAge()) {
            return ADULT;
        }
        
        // 年龄超出范围时，默认返回成人问卷
        return ADULT;
    }
}

