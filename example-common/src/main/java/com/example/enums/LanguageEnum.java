package com.example.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;

import java.util.Locale;

/**
 * 语言枚举
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/24
 */
@Getter
@RequiredArgsConstructor
public enum LanguageEnum {
    ZH_CN("zh-CN", Locale.SIMPLIFIED_CHINESE),
    EN_US("en-US", Locale.US);

    private final String code;
    private final Locale locale;

    public static String resolve(String acceptLanguage) {
        if (StringUtils.isBlank(acceptLanguage)) {
            return ZH_CN.code;
        }

        String[] parts = acceptLanguage.split(",");
        for (String part : parts) {
            String lang = part.split(";")[0].trim();
            // 将下划线转换为连字符，兼容 en_US 和 en-US 两种格式
            lang = lang.replace('_', '-');
            for (LanguageEnum le : values()) {
                if (le.code.equalsIgnoreCase(lang)) {
                    return le.code;
                }
            }
        }

        return ZH_CN.code;
    }

    public static Locale getLocale(String lang) {
        for (LanguageEnum enumLang : LanguageEnum.values()) {
            if (enumLang.getCode().equals(lang)) {
                return enumLang.getLocale();
            }
        }
        return Locale.ENGLISH;
    }
}
