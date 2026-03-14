package com.example.config.feign;

import cn.hutool.json.JSONUtil;
import feign.Logger;
import feign.Request;
import feign.Response;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StreamUtils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/**
 * 选择性Feign日志记录器
 * 对于 /api/internal/fetch_launch 接口返回 error_code=900004 时，完全不打印日志（包括请求和响应日志）
 * 指令不为空时正常打印完整日志
 * 其他接口正常打印完整日志
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2026/01/04
 */
@Slf4j
public class SelectiveFeignLogger extends Logger {

    private static final Integer SUPPRESS_ERROR_CODE = 900004;
    private static final String FETCH_LAUNCH_ENDPOINT = "/api/internal/fetch_launch";
    
    /**
     * 用于保存延迟打印的请求信息
     */
    private static class DeferredRequest {
        final String configKey;
        final Level logLevel;
        final Request request;
        
        DeferredRequest(String configKey, Level logLevel, Request request) {
            this.configKey = configKey;
            this.logLevel = logLevel;
            this.request = request;
        }
    }
    
    private static final ThreadLocal<DeferredRequest> DEFERRED_REQUEST = new ThreadLocal<>();

    @Override
    protected void log(String configKey, String format, Object... args) {
        // 直接使用 slf4j 记录日志，保持 Feign 日志格式
        String message = String.format(methodTag(configKey) + format, args);
        log.debug(message);
    }

    @Override
    protected void logRequest(String configKey, Level logLevel, Request request) {
        // 检查是否是 fetch_launch 接口
        boolean isFetchLaunch = configKey != null && (
                configKey.contains("fetchLaunchInstruction") || 
                configKey.contains(FETCH_LAUNCH_ENDPOINT) ||
                (configKey.contains("PanguServiceClient") && configKey.contains("fetchLaunch"))
        );
        
        if (isFetchLaunch) {
            // 对于 fetch_launch 接口，延迟打印请求日志（等待响应结果后再决定是否打印）
            // 先保存请求信息，等响应回来后再决定是否打印
            DEFERRED_REQUEST.set(new DeferredRequest(configKey, logLevel, request));
        } else {
            // 其他接口正常立即打印请求日志
            printRequest(configKey, logLevel, request);
        }
    }
    
    /**
     * 打印请求日志
     */
    private void printRequest(String configKey, Level logLevel, Request request) {
        if (request.body() != null && logLevel.ordinal() >= Level.FULL.ordinal()) {
            String bodyText = request.charset() != null
                    ? new String(request.body(), request.charset())
                    : new String(request.body());
            log(configKey, "---> %s %s HTTP/1.1", request.httpMethod(), request.url());
            request.headers().forEach((key, values) -> {
                values.forEach(value -> log(configKey, "%s: %s", key, value));
            });
            log(configKey, "");
            log(configKey, "%s", bodyText);
        } else {
            log(configKey, "---> %s %s HTTP/1.1", request.httpMethod(), request.url());
            if (logLevel.ordinal() >= Level.HEADERS.ordinal()) {
                request.headers().forEach((key, values) -> {
                    values.forEach(value -> log(configKey, "%s: %s", key, value));
                });
            }
        }
    }

    @Override
    protected Response logAndRebufferResponse(String configKey, Level logLevel, Response response, long elapsedTime) throws IOException {
        // 检查是否有延迟的请求日志
        DeferredRequest deferredRequest = DEFERRED_REQUEST.get();
        
        // 如果是 fetch_launch 接口（有延迟的请求），需要先检查响应体
        if (deferredRequest != null) {
            try {
                // 清理 ThreadLocal
                DEFERRED_REQUEST.remove();
                
                // 读取响应体检查 error_code
                if (response.body() == null) {
                    // 响应体为空，正常处理（打印请求和响应日志）
                    printRequest(deferredRequest.configKey, deferredRequest.logLevel, deferredRequest.request);
                    return logResponseNormal(configKey, logLevel, response, elapsedTime);
                }
                
                InputStream bodyStream = response.body().asInputStream();
                byte[] bodyData;
                try {
                    bodyData = StreamUtils.copyToByteArray(bodyStream);
                } catch (IOException e) {
                    // 读取响应体失败，正常处理
                    log.warn("读取 fetch_launch 响应体失败: {}", e.getMessage());
                    printRequest(deferredRequest.configKey, deferredRequest.logLevel, deferredRequest.request);
                    return logResponseNormal(configKey, logLevel, response, elapsedTime);
                }

                String bodyString = new String(bodyData, StandardCharsets.UTF_8);

                // 检查是否是 900004 错误码
                // 优先使用字符串匹配（简单可靠），然后使用 JSON 解析作为验证
                boolean shouldSuppress = false;
                String errorCodeStr = String.valueOf(SUPPRESS_ERROR_CODE);
                
                // 首先使用字符串匹配（最简单可靠的方式）
                if (bodyString.contains("\"error_code\":" + errorCodeStr) || 
                    bodyString.contains("\"error_code\": " + errorCodeStr) ||
                    bodyString.contains("\"error_code\":\"" + errorCodeStr + "\"")) {
                    shouldSuppress = true;
                } else {
                    // 字符串匹配失败，尝试 JSON 解析
                    try {
                        if (JSONUtil.isTypeJSON(bodyString)) {
                            Object errorCodeObj = JSONUtil.getByPath(JSONUtil.parseObj(bodyString), "error_code");
                            if (errorCodeObj != null) {
                                // 支持 Integer、Long、String 等类型
                                int errorCode = errorCodeObj instanceof Number 
                                        ? ((Number) errorCodeObj).intValue()
                                        : Integer.parseInt(String.valueOf(errorCodeObj));
                                shouldSuppress = SUPPRESS_ERROR_CODE.equals(errorCode);
                            }
                        }
                    } catch (Exception e) {
                        // JSON 解析失败，不抑制日志
                    }
                }

                // 重新构建响应（响应体已被读取，需要重新设置）
                Response rebufferedResponse = response.toBuilder()
                        .body(bodyData)
                        .build();

                if (shouldSuppress) {
                    // 如果是 900004，完全不打印任何日志（包括请求和响应），直接返回
                    return rebufferedResponse;
                }

                // 如果不是 900004，打印完整的请求和响应日志
                printRequest(deferredRequest.configKey, deferredRequest.logLevel, deferredRequest.request);
                return logResponseWithBody(configKey, logLevel, rebufferedResponse, bodyString, elapsedTime);

            } catch (Exception e) {
                // 解析失败时，使用默认处理（打印完整日志）
                DEFERRED_REQUEST.remove();
                printRequest(deferredRequest.configKey, deferredRequest.logLevel, deferredRequest.request);
                log.debug("解析 fetch_launch 响应体失败，使用默认logger: {}", e.getMessage());
                return logResponseNormal(configKey, logLevel, response, elapsedTime);
            }
        }

        // 其他接口正常处理（没有延迟请求的情况）
        return logResponseNormal(configKey, logLevel, response, elapsedTime);
    }

    /**
     * 正常记录响应日志（标准实现）
     */
    private Response logResponseNormal(String configKey, Level logLevel, Response response, long elapsedTime) throws IOException {
        if (logLevel.ordinal() >= Level.BASIC.ordinal()) {
            log(configKey, "<--- HTTP/1.1 %s %s (%sms)", response.status(), response.reason() != null ? response.reason() : "", elapsedTime);
        }
        if (logLevel.ordinal() >= Level.HEADERS.ordinal()) {
            response.headers().forEach((key, values) -> {
                values.forEach(value -> log(configKey, "%s: %s", key, value));
            });
            if (logLevel.ordinal() >= Level.FULL.ordinal() && response.body() != null) {
                byte[] bodyData = StreamUtils.copyToByteArray(response.body().asInputStream());
                if (bodyData.length > 0) {
                    String bodyText = new String(bodyData, StandardCharsets.UTF_8);
                    log(configKey, "");
                    log(configKey, "%s", bodyText);
                }
                // 重新构建响应，因为响应体已被读取
                return response.toBuilder().body(bodyData).build();
            }
        }
        return response;
    }

    /**
     * 记录响应日志（响应体已被读取的情况）
     */
    private Response logResponseWithBody(String configKey, Level logLevel, Response response, String bodyString, long elapsedTime) {
        if (logLevel.ordinal() >= Level.BASIC.ordinal()) {
            log(configKey, "<--- HTTP/1.1 %s %s (%sms)", response.status(), response.reason(), elapsedTime);
        }
        if (logLevel.ordinal() >= Level.HEADERS.ordinal()) {
            response.headers().forEach((key, values) -> {
                values.forEach(value -> log(configKey, "%s: %s", key, value));
            });
            if (logLevel.ordinal() >= Level.FULL.ordinal() && bodyString != null && !bodyString.isEmpty()) {
                log(configKey, "");
                log(configKey, "%s", bodyString);
            }
        }
        return response;
    }
}
