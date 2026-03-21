package com.example.model.internal.request;

import com.example.constants.RegexConstants;
import com.example.enums.GenderEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.io.Serial;
import java.time.LocalDate;

/**
 * 表单启动检测参数
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/01
 */
@Data
@Schema(description = "表单启动检测参数")
public class StartDetectionByManualReq extends StartDetectionReq {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * ID号码
     */
    @Schema(description = "id", example = "42082199910024519")
    @NotBlank(message = "ID号码不能为空")
    @Pattern(regexp = RegexConstants.BIZ_ID, message = "ID长度为 1-50 个字符，支持大小写字母、数字、下划线、中划线")
    private String idCard;

    /**
     * 姓名
     */
    @Schema(description = "姓名", example = "赵维康")
    @NotBlank(message = "姓名不能为空")
    private String name;

    /**
     * 性别
     */
    @Schema(description = "性别", example = "male")
    private GenderEnum gender;

    /**
     * 出生日期
     */
    @Schema(description = "出生日期", example = "1999-10-20")
    @Past(message = "出生日期必须是过去的时间")
    private LocalDate birthday;

    /**
     * 手机号
     */
    @Schema(description = "手机号", example = "13800138000")
    private String mobile;

    /**
     * 邮箱
     */
    @Schema(description = "邮箱", example = "zhaoweikang0818@airdoc.com")
    @Email(message = "邮箱格式不正确")
    private String email;

    /**
     * 是否发送报告
     */
    @Schema(description = "是否发送报告", example = "true")
    private Boolean sendReport;
}
