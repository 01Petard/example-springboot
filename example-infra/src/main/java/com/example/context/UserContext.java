package com.example.context;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * 用户上下文
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/01
 */
@Data
@NoArgsConstructor
public class UserContext implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    private Long id;

    /**
     * 机构ID
     */
    private String orgId;

    /**
     * pcode
     */
    private String pcode;

    /**
     * 是否开启人脸识别
     */
    private Boolean isFaceRecognitionEnabled = true;

    /**
     * 患者ID
     */
    private String patientId;

    /**
     * 用户名
     */
    private String username;

    /**
     * 用户昵称
     */
    private String nickname;

    /**
     * 用户性别 male or female
     */
    private String gender;

    /**
     * 用户的手机号
     */
    private String phone;

    /**
     * 微信open_id
     */
    private String openId;

    /**
     * 用户的年龄
     */
    private Integer age;

    /**
     * 用户的头像
     */
    private String avatar;

    /**
     * 终端类型
     */
    private String clientType;

    /**
     * 终端 ID
     */
    private String clientId;

    /**
     * 终端 User ID
     */
    private String deviceUserId;

    /**
     * 患者报告语言
     */
    private String language;
}
