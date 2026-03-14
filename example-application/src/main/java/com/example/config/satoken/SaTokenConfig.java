package com.example.config.satoken;

import cn.dev33.satoken.SaManager;
import cn.dev33.satoken.context.SaHolder;
import cn.dev33.satoken.context.model.SaRequest;
import cn.dev33.satoken.interceptor.SaInterceptor;
import cn.dev33.satoken.router.SaRouter;
import cn.dev33.satoken.sign.SaSignTemplate;
import cn.dev33.satoken.sign.SaSignUtil;
import cn.dev33.satoken.stp.StpUtil;
import com.example.config.satoken.sign.OpenApiSignTemplate;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import top.continew.starter.auth.satoken.autoconfigure.SaTokenExtensionProperties;
import top.continew.starter.core.constant.StringConstants;
import top.continew.starter.core.exception.BusinessException;

import java.util.Collection;

/**
 * Sa-Token 配置
 *
 * @author Charles7c
 * @author chengzi
 * @since 2022/12/19 22:13
 */
@Configuration
@RequiredArgsConstructor
public class SaTokenConfig {

    private final SaTokenExtensionProperties properties;
    private final LoginPasswordProperties loginPasswordProperties;
    private final OpenApiSignTemplate signTemplate;

    /**
     * SaToken 拦截器配置
     */
    @Bean
    public SaInterceptor saInterceptor() {
        SaManager.setSaSignTemplate(signTemplate);
        return new SaExtensionInterceptor(handle -> SaRouter.match(StringConstants.PATH_PATTERN)
                .notMatch(properties.getSecurity().getExcludes())
                .check(r -> {
                    // 如果包含 sign，进行 API 接口参数签名验证
                    SaRequest saRequest = SaHolder.getRequest();
                    Collection<String> paramNames = saRequest.getParamNames();
                    if (paramNames.stream().anyMatch(SaSignTemplate.sign::equals)) {
                        try {
                            SaSignUtil.checkRequest(saRequest);
                        } catch (Exception e) {
                            throw new BusinessException(e.getMessage());
                        }
                        return;
                    }
                    // 不包含 sign 参数，进行普通登录验证
                    StpUtil.checkLogin();
                    if (SaRouter.isMatchCurrURI(loginPasswordProperties.getExcludes())) {
                        return;
                    }
                }));
    }
}
