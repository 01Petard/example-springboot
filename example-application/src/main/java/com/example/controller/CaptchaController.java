package com.example.controller;

import cn.dev33.satoken.annotation.SaIgnore;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.lang.Dict;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.RandomUtil;
import com.example.annotation.NoRepeatRequest;
import com.example.config.captcha.CaptchaProperties;
import com.example.constants.CacheConstants;
import com.example.model.internal.response.CaptchaResp;
import com.wf.captcha.base.Captcha;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.mail.MessagingException;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import top.continew.starter.cache.redisson.util.RedisUtils;
import top.continew.starter.captcha.graphic.core.GraphicCaptchaService;
import top.continew.starter.core.autoconfigure.project.ProjectProperties;
import top.continew.starter.core.util.TemplateUtils;
import top.continew.starter.log.annotation.Log;
import top.continew.starter.messaging.mail.util.MailUtils;

import java.time.Duration;
import java.time.LocalDateTime;

/**
 * 验证码 API
 *
 * @author Charles7c
 * @since 2022/12/11 14:00
 */
@Tag(name = "验证码 API")
@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/captcha")
@Log(ignore = true)
@SaIgnore
public class CaptchaController {

    private final ProjectProperties projectProperties;
    private final CaptchaProperties captchaProperties;
    private final GraphicCaptchaService graphicCaptchaService;

    @Operation(summary = "获取图片验证码", description = "获取图片验证码（Base64编码，带图片格式：data:image/gif;base64）")
    @GetMapping("/image")
    public CaptchaResp getImageCaptcha() {
        String uuid = IdUtil.fastUUID();
        String captchaKey = CacheConstants.CAPTCHA_KEY_PREFIX + uuid;
        Captcha captcha = graphicCaptchaService.getCaptcha();
        long expireTime = LocalDateTimeUtil.toEpochMilli(LocalDateTime.now()
                .plusMinutes(captchaProperties.getExpirationInMinutes()));
        RedisUtils.set(captchaKey, captcha.text(), Duration.ofMinutes(captchaProperties.getExpirationInMinutes()));
        return CaptchaResp.of(uuid, captcha.toBase64(), expireTime);
    }

    /**
     * 获取邮箱验证码
     *
     * <p>
     * 限流规则：<br>
     * 1.同一邮箱同一模板，1分钟2条，1小时8条，24小时20条 <br>
     * 2、同一邮箱所有模板 24 小时 100 条 <br>
     * 3、同一 IP 每分钟限制发送 30 条
     * </p>
     *
     * @param email 邮箱
     * @return /
     */
    @Operation(summary = "获取邮箱验证码", description = "发送验证码到指定邮箱")
    @GetMapping("/mail")
    @NoRepeatRequest(lockTime = 60, limitType = NoRepeatRequest.Type.IP)
    public String getMailCaptcha(@NotBlank(message = "邮箱不能为空") @Email(message = "邮箱格式不正确") @RequestParam(value = "email") String email) throws MessagingException {
        CaptchaProperties.CaptchaMail captchaMail = captchaProperties.getMail();
        // 验证码
        String captcha = RandomUtil.randomNumbers(captchaMail.getLength());
        // 过期时间
        Long expiration = captchaMail.getExpirationInMinutes();
        // 发生邮件
        MailUtils.sendHtml(
                email,
                "【%s】邮箱验证码".formatted(projectProperties.getName()),
                TemplateUtils.render(captchaMail.getTemplatePath(), Dict.create()
                        .set("siteCopyright", "©2025 XXXX 版权所有")
                        .set("captcha", captcha)
                        .set("expiration", expiration))
        );
        // 设置邮箱验证码缓存
        String captchaKey = CacheConstants.CAPTCHA_KEY_PREFIX + email;
        RedisUtils.set(captchaKey, captcha, Duration.ofMinutes(expiration));
        return "发送成功，验证码有效期 %s 分钟".formatted(expiration);
    }
}
