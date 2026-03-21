package com.example.controller;

import cn.dev33.satoken.annotation.SaIgnore;
import com.example.annotation.NoRepeatRequest;
import com.example.service.TestService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.continew.starter.log.annotation.Log;

import java.io.Serializable;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Map;

/**
 * 测试 API
 *
 * @author zexiao.huang
 * @since 2026/3/14 15:33
 */
@Tag(name = "测试 API")
@Log(module = "测试")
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

    private final TestService testService;

    @Log(module = "测试模块", value = "进行系统的心跳监测")
    @Operation(summary = "获取邮箱验证码", description = "发送验证码到指定邮箱")
    @GetMapping("/heart")
    @NoRepeatRequest(lockTime = 5, limitType = NoRepeatRequest.Type.IP)
    public Map<String, Serializable> hello() {
        return testService.heart();
//        log.info("Received /hello request on port {}", port);
//
//        String springBootVersion = SpringBootVersion.getVersion();
//        String jdkVersion = System.getProperty("java.version");
//        String zonedTime = ZonedDateTime.now(DEFAULT_ZONE).format(ZONED_TIME_FORMATTER);
//        String localTime = LocalDateTime.now().format(LOCAL_TIME_FORMATTER);
//
//        return Map.of(
//                "springboot_version", springBootVersion,
//                "jdk_version", jdkVersion,
//                "port", port,
//                "zone", DEFAULT_ZONE,
//                "zonedTime", zonedTime,
//                "localTime", localTime
//        );
    }
}