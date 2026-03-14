package com.example.constants;

import java.util.Set;

/**
 * 系统相关常量
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/10
 */
public class SysConstants {

    /**
     * 盘古系统接口成功返回code
     */
    public static final Integer PANGU_RESP_SUCCESS_CODE = 0;

    /**
     * mpd算法服务接口成功返回code
     */
    public static final Integer MPD_ALGO_RESP_SUCCESS_CODE = 0;

    /**
     * vt-app-api服务接口成功返回code
     */
    public static final Integer VT_APP_API_RESP_SUCCESS_CODE = 0;

    /**
     * 毫米波云服务服务接口成功返回code
     */
    public static final Boolean RF_CLOUD_RESP_SUCCESS_CODE = Boolean.TRUE;

    /**
     * 盘古系统下发的设备启动命令的key
     */
    public static final String PANGU_DEVICE_LAUNCH_MSG_KEY = "launch";

    /**
     * 默认语言简体中文
     */
    public static final String DEFAULT_LANGUAGE = "zh-CN";

    /**
     * 支持的语言列表
     */
    public static final Set<String> LANGUAGE_SET = Set.of("zh-CN", "en-US");

    /**
     * 压力检测检测
     */
    public static final String PROJECT_HRV_ABBR = "hrv";

    /**
     * 登出 URI
     */
    public static final String LOGOUT_URI = "/api/account/logout";

    /**
     * 标准权重问卷编号前缀
     */
    public static final String STANDARD_QUESTIONNAIRE_NO_PREFIX = "STANDARD_";

    private SysConstants() {
        throw new IllegalStateException("Utility class");
    }
}
