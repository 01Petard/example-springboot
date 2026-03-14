package com.example.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import top.continew.starter.core.enums.BaseEnum;

import java.util.List;

/**
 * 上传业务分类
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/02
 */
@Getter
@RequiredArgsConstructor
public enum UploadBizTypeEnum implements BaseEnum<String> {
    /**
     * HRV的视频资源
     */
    HRV_VIDEO(
            "hrv-video",
            "HRV检查的视频资源",
            List.of("webm"),
            OssBucketEnum.VISION_ALI_HRV_VIDEO,
            "hrv-video",
            "yyyyMM"
    ),
    /**
     * HRV的人脸识别debug图片
     */
    HRV_FACE_IMG(
            "hrv-face-img",
            "HRV检查的人脸图片",
            List.of("jpg", "jpeg", "png"),
            OssBucketEnum.VISION_ALI_FACE_IMG,
            "face-img",
            "yyyyMMdd"
    );

    private final String value;
    private final String description;
    private final List<String> suffix;
    private final OssBucketEnum bucket;
    private final String path;
    private final String subDirFormat;
}
