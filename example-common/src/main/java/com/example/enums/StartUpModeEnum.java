package com.example.enums;

import cn.hutool.core.collection.ListUtil;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import top.continew.starter.core.enums.BaseEnum;

import java.net.URI;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * 启动模式类型枚举
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/01
 */
@Getter
@RequiredArgsConstructor
public enum StartUpModeEnum implements BaseEnum<String> {
    /**
     * 扫描微信二维码
     */
    QRCODE_WECHAT(
            "qrcode-wechat",
            "扫描微信二维码",
            "scan",
            "main",
            List.of("inland")
    ),
    /**
     * 浏览器扫描h5二维码
     */
    QRCODE_H5(
            "qrcode-h5",
            "使用浏览器扫描",
            "scan",
            "OVERSEAS_H5",
            List.of("oversea")
    ),
    /**
     * whatsapp扫描二维码
     */
    QRCODE_WHATSAPP(
            "qrcode-whatsapp",
            "使用Whatsapp APP扫码",
            "scan",
            "OVERSEAS_WHATSAPP",
            List.of("oversea")
    ),
    /**
     * 检测码启动
     */
    ACCESS_CODE(
            "access-code",
            "检测码启动",
            "input",
            "",
            List.of("inland")
    ),
    /**
     * 表单输入启动
     */
    MANUAL_ENTRY(
            "manual-entry",
            "表单输入启动",
            "form",
            "",
            ListUtil.empty()
    ),
    ;

    /**
     * 模式代号
     */
    private final String value;
    /**
     * 模式描述
     */
    private final String description;
    /**
     * 盘古系统中mpd配置模式
     */
    private final String panguMode;
    /**
     * 盘古系统二维码类型key
     */
    private final String panguQrcodekey;
    /**
     * 区域
     */
    private final List<String> regions;

    public static StartUpModeEnum getStartUpModeByPanguMode(String panguMode, boolean isOversea) {
        for (StartUpModeEnum startUpModeEnum : StartUpModeEnum.values()) {
            if (startUpModeEnum.getPanguMode().equals(panguMode) && startUpModeEnum.getRegions().contains(isOversea ? "oversea" : "inland")) {
                return startUpModeEnum;
            }
        }
        return StartUpModeEnum.QRCODE_WECHAT;
    }

    public static List<StartUpModeEnum> getStartUpModesByPanguMode(String panguMode, boolean isOversea) {
        List<StartUpModeEnum> startUpModeEnums = new ArrayList<>();
        for (StartUpModeEnum startUpModeEnum : StartUpModeEnum.values()) {
            if (startUpModeEnum.getPanguMode().equals(panguMode) && startUpModeEnum.getRegions().contains(isOversea ? "oversea" : "inland")) {
                startUpModeEnums.add(startUpModeEnum);
            }
        }
        return startUpModeEnums;
    }

    public static StartUpModeEnum getStartUpModeByPanguQrcodeKey(String panguQrcodekey) {
        for (StartUpModeEnum startUpModeEnum : StartUpModeEnum.values()) {
            if (startUpModeEnum.getPanguQrcodekey().equals(panguQrcodekey)) {
                return startUpModeEnum;
            }
        }
        return null;
    }

    public String appendLanguageToUrl(String url, String language) {
        if (StringUtils.isBlank(language)) {
            return url;
        }
        return switch (this) {
            case QRCODE_H5 -> appendLanguageParam(url, language); // query 参数拼接
            case QRCODE_WHATSAPP -> appendLanguageForWaMeUrl(url, language); // text 内拼接
            default -> url; // 不处理
        };
    }

    /**
     * 通用 query 参数拼接
     */
    private String appendLanguageParam(String url, String language) {
        try {
            URI uri = new URI(url);
            String query = uri.getQuery();
            String newQuery = (query == null ? "" : query + "&") +
                    "language=" + URLEncoder.encode(language, StandardCharsets.UTF_8);

            return new URI(
                    uri.getScheme(),
                    uri.getAuthority(),
                    uri.getPath(),
                    newQuery,
                    uri.getFragment()
            ).toString();
        } catch (Exception e) {
            // fallback 简单拼接
            return url + (url.contains("?") ? "&" : "?") + "language=" + language;
        }
    }

    /**
     * WhatsApp 专用：在 text 参数内追加语言
     */
    private String appendLanguageForWaMeUrl(String url, String language) {
        if (StringUtils.isBlank(language) || StringUtils.isBlank(url)) {
            return url;
        }
        try {
            URI uri = new URI(url);
            String query = uri.getRawQuery(); // 用 rawQuery，避免二次解码
            if (query == null || !query.contains("text=")) {
                return url;
            }

            String[] params = query.split("&");
            for (int i = 0; i < params.length; i++) {
                if (params[i].startsWith("text=")) {
                    // 取出原始的 text 值 (未解码)
                    String originalValue = params[i].substring(5);
                    // decode → 得到 "SN: 020838"
                    String decoded = URLDecoder.decode(originalValue, StandardCharsets.UTF_8);
                    // 拼接语言 → "SN: 020838;lang: en-US"
                    String appended = decoded + ";lang: " + language;
                    // 重新 encode（注意替换 + → %20）
                    String encoded = URLEncoder.encode(appended, StandardCharsets.UTF_8)
                            .replace("+", "%20");
                    // 更新参数
                    params[i] = "text=" + encoded;
                }
            }

            // 手工拼接 query，避免 URI.toString() 再次 encode
            String newQuery = String.join("&", params);
            return uri.getScheme() + "://" + uri.getAuthority() + uri.getPath() + "?" + newQuery;

        } catch (Exception e) {
            return url;
        }
    }
}
