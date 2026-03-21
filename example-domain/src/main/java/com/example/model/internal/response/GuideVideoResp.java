package com.example.model.internal.response;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 引导视频响应类
 *
 * @author zexiao.huang
 * @since 2025/10/28 21:06
 */
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GuideVideoResp {
    /**
     * 视频标题
     */
    private String videoTitle;


    /**
     * 视频播放地址
     */
    private String videoUrl;


    /**
     * 视频缩略图地址
     */
    private String thumbnailUrl;
}
