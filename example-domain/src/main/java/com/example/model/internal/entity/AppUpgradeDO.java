package com.example.model.internal.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 应用升级表
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/12
 */
@Data
@TableName("sys_app_upgrade")
public class AppUpgradeDO extends BaseDO {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 版本
     */
    private String version;

    /**
     * 数字化版本
     */
    private Integer numericVersion;

    /**
     * 设备型号
     */
    private String deviceMode;

    /**
     * 版本说明
     */
    private String introduce;

    /**
     * 发布日期
     */
    private LocalDate publishDate;

    /**
     * 应用包的下载地址
     */
    private String appUrl;

    /**
     * 应用包的大小
     */
    private Long appSize;

    /**
     * apk数据签名
     */
    private String digitalSignature;

    /**
     * 是否是 推送版本
     */
    private Boolean isLastStable;

    /**
     * 是否是 强制升级
     */
    private Boolean isForce;

    /**
     * 删除时间
     */
    private LocalDateTime deletedAt;
}
