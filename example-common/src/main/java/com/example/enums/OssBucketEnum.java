package com.example.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import top.continew.starter.core.enums.BaseEnum;

/**
 * 对象存储
 *
 * @Author: zhaoweikang0818@airdoc.com
 * @Date: 2023/08/15
 */
@Getter
@AllArgsConstructor
public enum OssBucketEnum implements BaseEnum<String> {
    /**
     * 阿里云存储hrv-video
     */
    VISION_ALI_HRV_VIDEO(
            "test-airdoc-ada",
            "aliyun",
            "test-ada-res.airdoc.com",
            true,
            "public"),
    /**
     * 阿里云存储face_id
     */
    VISION_ALI_FACE_IMG(
            "airdoc-ada",
            "aliyun",
            "ada-res.airdoc.com",
            true,
            "public");

    private final String value;
    private final String description;
    private final String domain;
    private final Boolean https;
    private final String acl;
}
