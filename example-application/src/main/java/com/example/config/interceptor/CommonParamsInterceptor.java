package com.example.config.interceptor;

import cn.hutool.core.util.ReflectUtil;
import cn.hutool.extra.servlet.JakartaServletUtil;
import com.example.context.CommonParametersContext;
import com.example.context.CommonParametersHolder;
import com.example.context.UserContextHolder;
import com.example.enums.LanguageEnum;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.slf4j.MDC;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import top.continew.starter.web.model.R;

import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * 获取公共参数拦截器
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/05
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class CommonParamsInterceptor implements HandlerInterceptor {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();
    private static final String TRACE_ID_ATTRIBUTE = "traceId";
    private static final String DEVICE_SN_ATTRIBUTE = "deviceSn";
    private static final Map<String, String> HEADER_TO_COMMON_PARAMS = createHeaderToCommonParams();

    private static Map<String, String> createHeaderToCommonParams() {
        Map<String, String> map = new HashMap<>(8);
        map.put("x-device-sn", "deviceSn");
        map.put("x-device-mode", "deviceMode");
        map.put("x-app-version", "appVersion");
        map.put("x-frontend-version", "frontendVersion");
        map.put("x-airdoc-client", "clientNo");
        map.put("x-rom-version", "romVersion");
        map.put("authorization", "authorization");
        map.put("accept-language", "language");
        return map;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, @NotNull HttpServletResponse response, @NotNull Object handler) throws Exception {
        if (HttpMethod.OPTIONS.name().equals(request.getMethod())) {
            response.setContentType("application/json; charset=utf-8");
            response.getWriter().write(OBJECT_MAPPER.writeValueAsString(R.ok()));
            return false;
        }

        CommonParametersContext context = this.extractCommonParameters(request);
        CommonParametersHolder.setContext(context);
        MDC.put(TRACE_ID_ATTRIBUTE, context.getTraceId());
        MDC.put(DEVICE_SN_ATTRIBUTE, context.getDeviceSn());

        return true;
    }

    /**
     * 解析header获取公共参数dto
     *
     * @param request 请求request
     * @return 公共参数dto
     */
    private CommonParametersContext extractCommonParameters(HttpServletRequest request) {
        CommonParametersContext context = new CommonParametersContext();
        context.setClientIp(JakartaServletUtil.getClientIP(request));
        context.setTraceId(UUID.randomUUID().toString());
        context.setRequestUri(request.getRequestURI());
        context.setRequestMethod(request.getMethod());

        populateHeaders(request, context);

        return context;
    }

    /**
     * 将header中关键信息写入holder
     *
     * @param request 请求request
     * @param context 公共参数context
     */
    private void populateHeaders(HttpServletRequest request, CommonParametersContext context) {
        Enumeration<String> headerNames = request.getHeaderNames();
        while (headerNames.hasMoreElements()) {
            String headerName = headerNames.nextElement();
            String param = HEADER_TO_COMMON_PARAMS.get(headerName.toLowerCase());
            if (StringUtils.isNotBlank(param)) {
                String headerValue = request.getHeader(headerName);
                if ("language".equals(param)) {
                    String resolvedLang = LanguageEnum.resolve(headerValue);
                    ReflectUtil.setFieldValue(context, param, resolvedLang);
                } else {
                    ReflectUtil.setFieldValue(context, param, headerValue);
                }
            }
        }
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        MDC.remove(TRACE_ID_ATTRIBUTE);
        MDC.remove(DEVICE_SN_ATTRIBUTE);
        CommonParametersHolder.clearContext();
        UserContextHolder.clearContext();
    }
}
