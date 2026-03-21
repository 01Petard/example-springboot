package com.example.model.internal.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 用户信息
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/01
 */
@Data
@Builder
@Schema(description = "用户信息")
public class UserInfoResp implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @Schema(description = "ID", example = "1")
    private Long id;

    /**
     * accessCode
     */
    @Schema(description = "拍摄号", example = "kdklskk")
    private String accessCode;

    /**
     * pCode
     */
    @Schema(description = "拍摄号pcode", example = "kdklskk")
    private String pCode;

    /**
     * 用户名
     */
    @Schema(description = "用户名", example = "zhangsan")
    private String username;

    /**
     * 性别
     */
    @Schema(description = "性别", example = "male")
    private String gender;

    /**
     * 年龄
     */
    @Schema(description = "年龄", example = "18")
    private Integer age;

    /**
     * 手机号码
     */
    @Schema(description = "手机号码", example = "8888")
    private String phone;

    /**
     * 头像地址
     */
    @Schema(description = "头像地址", example = "https://himg.bdimg.com/sys/portrait/item/public.1.81ac9a9e.rf1ix17UfughLQjNo7XQ_w.jpg")
    private String avatar;
}
