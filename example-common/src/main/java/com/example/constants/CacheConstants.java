package com.example.constants;

import top.continew.starter.core.constant.StringConstants;

/**
 * 缓存相关常量
 *
 * @author zexiao.huang
 * @since 2025/04/10
 */
public final class CacheConstants {

    /**
     * 分隔符
     */
    public static final String DELIMITER = StringConstants.COLON;

    /**
     * 验证码键前缀
     */
    public static final String CAPTCHA_KEY_PREFIX = "CAPTCHA" + DELIMITER;

    /**
     * 系统心跳监测
     */
    public static final String SYS_HEART_BEAT_MONITORING = "SYS_HEART_BEAT_MONITORING" + DELIMITER;

    /**
     * 设备微信登记二维码缓存间前缀
     */
    public static final String DEVICE_WX_REG_QRCODE_PREFIX = "MPD_DEVICE_QRCODE" + DELIMITER;

    /**
     * 多模态心理检测项目列表前缀
     */
    public static final String MPD_PROJECT_LIST_KEY_PREFIX = "MPD_PROJECT_LIST" + DELIMITER;

    /**
     * 多模态项目的单个检查项目详情
     */
    public static final String MPD_PROJECT_INFO_KEY_PREFIX = "MPD_PROJECT_INFO" + DELIMITER;

    /**
     * 多模态设备基础信息前缀
     */
    public static final String MPD_DEVICE_INFO_KEY_PREFIX = "MPD_DEVICE_INFO" + DELIMITER;

    /**
     * 多模态机构基础信息前缀
     */
    public static final String MPD_ORG_INFO_KEY_PREFIX = "MPD_ORG_INFO" + DELIMITER;

    /**
     * 机构是否开启人脸识别
     */
    public static final String MPD_ORG_FACE_RECOGNITION_KEY = "MPD_ORG_FACE_RECOGNITION";

    /**
     * 获取自定义升级版本信息
     */
    public static final String MPD_DEVICE_CUSTOM_APP_UPGRADE_KEY_PREFIX = "MPD_DEVICE_CUSTOM_APP_UPGRADE" + DELIMITER;

    /**
     * 获取自定义前端升级版本信息
     */
    public static final String MPD_DEVICE_CUSTOM_FRONTEND_UPGRADE_KEY_PREFIX = "MPD_DEVICE_CUSTOM_FRONTEND_UPGRADE" + DELIMITER;

    /**
     * 评估单人脸图片URL列表缓存前缀（使用评估单号作为key）
     */
    public static final String MPD_ASSESSMENT_FACE_IMG_URLS_KEY_PREFIX = "MPD_ASSESSMENT_FACE_IMG_URLS" + DELIMITER;

    /**
     * 分数分布调整前缀
     */
    public static final String MPD_HRV_SCORE_DISTRIBUTION_KEY_PREFIX = "MPD_HRV_SCORE_DISTRIBUTION" + DELIMITER;

    /**
     * 问卷选项分数映射缓存前缀
     */
    public static final String MPD_QUESTIONNAIRE_OPTION_SCORE_KEY_PREFIX = "MPD_QUESTIONNAIRE_OPTION_SCORE" + DELIMITER;

    private CacheConstants() {
        throw new IllegalStateException("Utility class");
    }
}
