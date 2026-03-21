package com.example.model.internal.entity;

import com.example.enums.DisEnableStatusEnum;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import top.continew.starter.extension.crud.model.entity.BaseIdDO;

import java.io.Serial;

/**
 * 引导视频
 *
 * @author zexiao.huang
 * @since 2025/10/28 20:48
 */
@Data
@TableName("sys_guide_video")
public class GuideVideoDO extends BaseIdDO {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 语言编码
     */
    private String language;

    /**
     * 状态
     */
    private DisEnableStatusEnum status;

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
