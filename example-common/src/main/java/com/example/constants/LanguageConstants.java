package com.example.constants;

/**
 * 语言相关常量
 *
 * @author zexiao.huang
 * @since 2026/3/21 17:17
 */
public final class LanguageConstants {

    // ================== 中文 ==================
    public static final String ZH_CN = "zh-CN"; // 简体中文（中国大陆）
    public static final String ZH_TW = "zh-TW"; // 繁体中文（中国台湾）
    public static final String ZH_HK = "zh-HK"; // 繁体中文（中国香港）

    // ================== 英文 ==================
    public static final String EN_US = "en-US"; // 英语（美国）
    public static final String EN_GB = "en-GB"; // 英语（英国）

    // ================== 日语 / 韩语 ==================
    public static final String JA_JP = "ja-JP"; // 日语（日本）
    public static final String KO_KR = "ko-KR"; // 韩语（韩国）

    // ================== 欧洲常用 ==================
    public static final String FR_FR = "fr-FR"; // 法语（法国）
    public static final String DE_DE = "de-DE"; // 德语（德国）
    public static final String ES_ES = "es-ES"; // 西班牙语（西班牙）
    public static final String IT_IT = "it-IT"; // 意大利语（意大利）
    public static final String PT_PT = "pt-PT"; // 葡萄牙语（葡萄牙）
    public static final String RU_RU = "ru-RU"; // 俄语（俄罗斯）

    // ================== 东南亚 ==================
    public static final String TH_TH = "th-TH"; // 泰语（泰国）
    public static final String VI_VN = "vi-VN"; // 越南语（越南）
    public static final String ID_ID = "id-ID"; // 印尼语（印尼）
    public static final String MS_MY = "ms-MY"; // 马来语（马来西亚）

    // ================== 中东 ==================
    public static final String AR_SA = "ar-SA"; // 阿拉伯语（沙特）

    // ================== 默认语言 ==================
    public static final String DEFAULT = ZH_CN;

    private LanguageConstants() {
        throw new IllegalStateException("Utility class");
    }

}
