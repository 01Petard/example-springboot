package com.example.controller;

import cn.dev33.satoken.annotation.SaIgnore;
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

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

/**
 * @author zexiao.huang
 * @since 2026/3/14 15:33
 */
@Tag(name = "账号 API")
@Log(module = "账号")
@Slf4j
@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/demo")
@SaIgnore
public class DemoController {

    @Value("${server.port}")
    private String port;

    private static final DateTimeFormatter ZONED_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss XXX");
    private static final DateTimeFormatter LOCAL_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final ZoneId DEFAULT_ZONE = ZoneId.of("Asia/Shanghai");

    @Log(module = "Demo测试")
    @GetMapping("/hello")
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