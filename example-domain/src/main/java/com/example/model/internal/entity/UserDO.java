package com.example.model.internal.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
/**
 * @author zexiao.huang
 * @since 2026/3/21 21:32
 */
@Data
@TableName("sys_user")
public class UserDO implements Serializable {

    private Long id;

    /** 组织ID */
    private Long orgId;

    /** 用户名 */
    private String username;

    /** 昵称 */
    private String nickname;

    /** 密码 */
    private String password;

    /** 性别（0未知 1男 2女） */
    private Integer gender;

    /** 邮箱 */
    private String email;

    /** 手机号 */
    private String phone;

    /** 头像URL */
    private String avatar;

    /** 描述 */
    private String description;

    /** 状态（1启用 0禁用） */
    private Integer status;

    /** 是否系统用户 */
    private Boolean isSystem;

    /** 密码重置时间 */
    private LocalDateTime pwdResetTime;

    /** 部门ID */
    private Long deptId;

    /** 创建人 */
    private Long createUser;

    /** 创建时间 */
    private LocalDateTime createTime;

    /** 更新人 */
    private Long updateUser;

    /** 更新时间 */
    private LocalDateTime updateTime;

    /** 最后登录时间 */
    private LocalDateTime lastLoginTime;

    /** 最后登录IP */
    private String lastLoginIp;

    /** 登录次数 */
    private Integer loginCount;
}