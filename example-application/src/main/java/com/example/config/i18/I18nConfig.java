package com.example.config.i18;

import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;

/**
 * 国际化配置
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/26
 */
@Configuration
public class I18nConfig {

    @Bean
    public MessageSource messageSource() {
        ReloadableResourceBundleMessageSource messageSource = new ReloadableResourceBundleMessageSource();
        // i18n文件路径
        messageSource.setBasename("classpath:i18n/messages");
        // 防止乱码
        messageSource.setDefaultEncoding("UTF-8");
        // 不使用系统默认
        messageSource.setFallbackToSystemLocale(false);
        return messageSource;
    }
}
