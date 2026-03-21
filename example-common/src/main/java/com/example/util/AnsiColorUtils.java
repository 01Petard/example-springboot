package com.example.util;

/**
 * AnsiColorUtils
 * @author zexiao.huang
 * @since 2025-07-03 10:15:29
 */
public class AnsiColorUtils {

    // 前缀和后缀
    private static final String PREFIX = "\u001B[";
    private static final String SUFFIX = "m";
    private static final String RESET = "\u001B[0m";

    // 前景色（文字颜色）
    public static final String BLACK = "30";
    public static final String RED = "31";
    public static final String GREEN = "32";
    public static final String YELLOW = "33";
    public static final String BLUE = "34";
    public static final String MAGENTA = "35";
    public static final String CYAN = "36";
    public static final String WHITE = "37";

    // 背景色
    public static final String BG_BLACK = "40";
    public static final String BG_RED = "41";
    public static final String BG_GREEN = "42";
    public static final String BG_YELLOW = "43";
    public static final String BG_BLUE = "44";
    public static final String BG_MAGENTA = "45";
    public static final String BG_CYAN = "46";
    public static final String BG_WHITE = "47";

    // 样式
    public static final String BOLD = "1";
    public static final String UNDERLINE = "4";
    public static final String REVERSE = "7";

    /**
     * 构造带样式的文本
     * @param text   文本内容
     * @param styles 样式/颜色代码
     * @return 彩色字符串
     */
    public static String format(String text, String... styles) {
        String styleCode = String.join(";", styles);
        return PREFIX + styleCode + SUFFIX + text + RESET;
    }

    // 示例快速方法（可按需扩展）
    public static String success(String msg) {
        return format(msg, GREEN);
    }

    public static String error(String msg) {
        return format(msg, RED, BOLD);
    }

    public static String warning(String msg) {
        return format(msg, YELLOW);
    }

    public static String init(String msg) {
        return format(msg, BG_GREEN, BLACK);
    }

    public static String info(String msg) {
        return format(msg, BG_CYAN, BLACK);
    }

    public static String highlight(String msg) {
        return format(msg, BG_YELLOW, BLACK);
    }
}

