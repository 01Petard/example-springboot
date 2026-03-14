package com.example.constants;

/**
 * 三方业务系统的常量
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/16
 */
public class ThirdSystemConstants {

    /**
     * 盘古系统调用鉴权密钥
     */
    public static final String PANGU_INTERNAL_SECRET = "AirdocCTWFUS001";

    /**
     * 盘古系统多模态设备代号
     */
    public static final String PANGU_MPD_DEVICE_MODEL = "mit";

    /**
     * 是否检测完成立即展示hrv报告
     */
    public static final String SHOW_LOCAL_HRV_REPORT = "1";

    /**
     * 盘古系统手机号为空时的默认手机号
     */
    public static final String PANGU_PHONE_EMPTY_DEFAULT = "18601234567";

    private ThirdSystemConstants() {
        throw new IllegalStateException("Utility class");
    }
}
