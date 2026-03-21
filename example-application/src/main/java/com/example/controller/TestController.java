package com.example.controller;

import cn.dev33.satoken.annotation.SaIgnore;
import com.example.constants.CacheConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringBootVersion;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.continew.starter.log.annotation.Log;
import top.continew.starter.ratelimiter.annotation.RateLimiter;
import top.continew.starter.ratelimiter.annotation.RateLimiters;
import top.continew.starter.ratelimiter.enums.LimitType;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * 测试 API
 *
 * @author zexiao.huang
 * @since 2026/3/14 15:33
 */
@Tag(name = "账号 API")
@Log(module = "账号")
@Slf4j
@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/test")
@SaIgnore
public class TestController {

    @Value("${server.port}")
    private String port;

    private static final DateTimeFormatter ZONED_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss XXX");
    private static final DateTimeFormatter LOCAL_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final ZoneId DEFAULT_ZONE = ZoneId.of("Asia/Shanghai");

    @Log(module = "测试模块", value = "进行系统的心跳监测")
    @Operation(summary = "获取邮箱验证码", description = "发送验证码到指定邮箱")
    @GetMapping("/heart")
    @RateLimiters({
            @RateLimiter(
                    name = CacheConstants.SYS_HEART_BEAT_MONITORING,
                    key = "#request.remoteAddr",
                    rate = 5, interval = 1, unit = TimeUnit.MINUTES,
                    type = LimitType.IP,
                    message = "获取验证码操作太频繁，请稍后再试"
            )})
    public Map<String, Serializable> hello() {
        log.info("Received /hello request on port {}", port);

        String springBootVersion = SpringBootVersion.getVersion();
        String jdkVersion = System.getProperty("java.version");
        String zonedTime = ZonedDateTime.now(DEFAULT_ZONE).format(ZONED_TIME_FORMATTER);
        String localTime = LocalDateTime.now().format(LOCAL_TIME_FORMATTER);

        return Map.of(
                "springboot_version", springBootVersion,
                "jdk_version", jdkVersion,
                "port", port,
                "zone", DEFAULT_ZONE,
                "zonedTime", zonedTime,
                "localTime", localTime
        );
    }
}