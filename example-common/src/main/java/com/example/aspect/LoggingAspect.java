package com.example.aspect;

import jakarta.servlet.ServletInputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * 日志切面类，使用 SLF4J-MDC 实现 TraceId 全链路追踪。
 * 对所有带 @RestController 注解的公共方法进行前置、环绕、后置和异常通知，
 * 并在日志中注入唯一 traceId 以及请求执行耗时。
 * 使用时需在日志框架（例如 Logback）的 pattern 中添加：
 * %X{traceId}
 * 例：<pattern>[%d{yyyy-MM-dd HH:mm:ss.SSS}] [%X{traceId}] %-5level %logger{36} - %msg%n</pattern>
 * @author zexiao.huang
 * @since 2025-05-06 13:25:38
 */
@Aspect
@Component
@Slf4j
public class LoggingAspect {

    /**
     * ThreadLocal 中存储方法开始时间，用于计算耗时
     */
    private static final ThreadLocal<Long> START_TIME = new ThreadLocal<>();

    /**
     * 切点：所有顶层 @RestController 类中的所有 public 方法
     */
    @Pointcut("within(@org.springframework.web.bind.annotation.RestController *)")
    public void restController() {
    }

    /**
     * 环绕通知：执行目标方法，记录 traceId、入参、耗时、出参、异常及 HTTP 状态码
     */
    @Around("restController()")
    public Object around(ProceedingJoinPoint pjp) throws Throwable {
        ServletRequestAttributes attrs = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attrs == null) {
            // 没有请求上下文，直接放行
            return pjp.proceed();
        }

        HttpServletRequest request = attrs.getRequest();
        HttpServletResponse response = attrs.getResponse();

        // 过滤 Swagger/Knife4j 的文档相关请求
        String uri = request.getRequestURI();
        if (isSwaggerRequest(uri)) {
            // 是 Swagger 请求，跳过日志记录，直接执行原方法
            log.debug("[] >>> 忽略 Swagger 请求: {}", uri);
            return pjp.proceed();
        }

        START_TIME.set(System.currentTimeMillis());
        // 生成 traceId并添加到 MDC 中
        String traceId = generateTraceId();
        MDC.put("sunny-baer", traceId);

        logRequestStart(request, pjp);

        try {
            // 执行业务逻辑
            Object result = pjp.proceed();

            // 请求成功结束
            logRequestSuccess(pjp, request, result, response);
            return result;

        } catch (Throwable ex) {
            // 请求失败，记录异常
            logRequestError(pjp, request, ex, response);
            if (response != null && response.isCommitted()) {
                // 响应已提交，不能修改状态码
                throw ex;
            }
            if (response != null) {
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            }
            throw ex;
        } finally {
            START_TIME.remove();
        }
    }

    /**
     * 判断是否为 Swagger 相关的请求，用于日志切面过滤
     */
    private boolean isSwaggerRequest(String uri) {
        return uri.startsWith("/v3/api-docs") ||
                uri.startsWith("/swagger-ui") ||
                uri.startsWith("/knife4j") ||
                uri.startsWith("/webjars") ||
                uri.startsWith("/doc.html");
    }

    /**
     * 生成 traceId
     */
    private String generateTraceId() {
        return System.currentTimeMillis() + "-" + UUID.randomUUID().toString().substring(0, 8);
    }

    /**
     * 记录请求开始
     */
    private void logRequestStart(HttpServletRequest request, ProceedingJoinPoint pjp) {
        log.info("\n[] >>> 请求开始: {}, {} {}, 参数: {}",
                request.getRequestURL(),
                request.getMethod(),
                request.getRequestURI(),
                getRequestParams(request, pjp.getArgs())
        );
    }

    /**
     * 请求成功结束
     */
    private void logRequestSuccess(ProceedingJoinPoint pjp, HttpServletRequest request, Object result, HttpServletResponse response) {
        long elapsed = System.currentTimeMillis() - START_TIME.get();
        int status = response != null ? response.getStatus() : -1;

        String callChain = buildCallChain(pjp);

        log.info("[] <<< 请求结束: 状态码: {}, 耗时 {} ms, 调用链: {}",
                status,
                elapsed,
                callChain
        );
    }

    /**
     * 请求异常结束（含调用链 + 异常栈位置）
     */
    private void logRequestError(ProceedingJoinPoint pjp, HttpServletRequest request, Throwable ex, HttpServletResponse response) {
        long elapsed = System.currentTimeMillis() - START_TIME.get();
        int status = response != null ? response.getStatus() : -1;

        // 如果状态码是200，说明未被全局异常处理器处理，设为默认500
        if (status == HttpServletResponse.SC_OK) {
            status = HttpServletResponse.SC_INTERNAL_SERVER_ERROR;
        }

        String callChain = buildCallChain(pjp);
        String errorLocation = getFirstAppStackTraceElement(ex);

        log.error("[] <<< 请求异常: 状态码: {}, 耗时 {} ms, 调用链: {}, 异常原因: {}: {}, 异常位置: {}",
                status,
                elapsed,
                callChain,
                ex.getClass().getSimpleName(), ex.getMessage(),
                errorLocation
        );
    }


    private final static String LOG_CAPTURED_PACKAGE_NAME = "com.";

    /**
     * 构建调用链（只能获取Controller这一层的参数）
     */
    private String buildCallChain(ProceedingJoinPoint pjp) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();

        String argsStr = Arrays.stream(pjp.getArgs())
                .map(this::safeToString)
                .collect(Collectors.joining(","));

        String methodWithArgs = pjp.getSignature().getDeclaringType().getSimpleName()
                + "." + pjp.getSignature().getName()
                + "(" + argsStr + ")";

        return Arrays.stream(stackTrace)
                .filter(el -> el.getClassName().startsWith(LOG_CAPTURED_PACKAGE_NAME))
                .filter(el -> !el.getClassName().contains(this.getClass().getName()))
                .map(el -> {
                    String className = el.getClassName();

                    int proxyIndex = className.indexOf("$$");
                    if (proxyIndex != -1) {
                        className = className.substring(0, proxyIndex);
                    }

                    int lastDot = className.lastIndexOf(".");
                    if (lastDot != -1) {
                        className = className.substring(lastDot + 1);
                    }

                    String methodName = el.getMethodName();

                    // 只给入口方法加参数
                    if (methodName.equals(pjp.getSignature().getName())) {
                        return "[" + methodWithArgs + "]";
                    }

                    return "[" + className + "." + methodName + "()]";
                })
                .distinct()
                .limit(10)
                .collect(Collectors.joining(" -> "));
    }

    /**
     * 获取请求方法的参数
     * <p></p>
     * 同时保证安全输出，避免以下情况：
     *      1. 参数是对象 → 打印一坨内存地址
     *      2. 参数是大对象 → 日志爆炸
     * @param arg  请求入参
     * @return 参数名
     */
    private String safeToString(Object arg) {
        if (arg == null) {
            return "null";
        }

        // 基础类型直接输出
        if (arg instanceof Number || arg instanceof String || arg instanceof Boolean) {
            return arg.toString();
        }

        // 避免打印 HttpServletRequest 等大对象
        return arg.getClass().getSimpleName();
    }


    /**
     * 获取异常发生的首个业务代码位置
     */
    private String getFirstAppStackTraceElement(Throwable ex) {
        for (StackTraceElement el : ex.getStackTrace()) {
            if (el.getClassName().startsWith(LOG_CAPTURED_PACKAGE_NAME)) {
                return el.getClassName().replace(LOG_CAPTURED_PACKAGE_NAME + ".", "") + ":" + el.getLineNumber();
            }
        }
        return "未知异常位置";
    }

    /**
     * 获取 HTTP 请求参数：包括 URL 参数、请求体和文件名
     */
    private String getRequestParams(HttpServletRequest request, Object[] args) {
        Map<String, Object> params = new HashMap<>();
        // 查询参数
        request.getParameterMap().forEach((k, v) -> params.put(k, String.join(",", v)));
        // 请求体内容（仅 POST/PUT）
        if ("POST".equalsIgnoreCase(request.getMethod())
                || "PUT".equalsIgnoreCase(request.getMethod())) {
            try (ServletInputStream in = request.getInputStream();
                 BufferedReader reader = new BufferedReader(new InputStreamReader(in))) {
                StringBuilder body = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    body.append(line);
                }
                if (!body.isEmpty()) {
                    params.put("body", body.toString());
                }
            } catch (IOException e) {
                log.error("读取请求体失败", e);
            }
        }
        // MultipartFile 文件参数
        for (Object arg : args) {
            if (arg instanceof MultipartFile file) {
                params.put(file.getName(), file.getOriginalFilename());
            }
        }
        return params.toString();
    }
}