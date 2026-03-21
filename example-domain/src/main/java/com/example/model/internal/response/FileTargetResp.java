package com.example.model.internal.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * 上传文件响应
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/02
 */
@Data
@Builder
@Schema(description = "上传文件响应")
public class FileTargetResp {
    /**
     * 存储云厂商
     */
    @Schema(description = "存储云厂商")
    private String provider;

    /**
     * bucket
     */
    @Schema(description = "bucket")
    private String bucket;

    /**
     * 主路径
     */
    @Schema(description = "主路径")
    private String path;

    /**
     * 子级自生成目录
     */
    @Schema(description = "子级自生成目录")
    private String subDir;

    /**
     * 文件名称
     */
    @Schema(description = "文件名称")
    private String fileName;

    /**
     * 文件扩展名
     */
    @Schema(description = "文件扩展名")
    private String ext;

    /**
     * 完整的文件路径目录
     */
    @Schema(description = "完整的文件路径目录")
    private String fullPath;

    /**
     * 存储云厂商
     */
    @Schema(description = "可访问地址")
    private String url;
}
