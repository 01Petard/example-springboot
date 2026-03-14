package com.example.utils;

import com.example.enums.LanguageEnum;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;

import java.util.Locale;

/**
 * 本地语言
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2023/02/01
 */
@Component
public class LocaleMessageUtils {

    private static MessageSource messageSource;

    @Autowired
    public LocaleMessageUtils(MessageSource messageSource) {
        LocaleMessageUtils.messageSource = messageSource;
    }

    private LocaleMessageUtils() {
        throw new IllegalStateException("Utility class");
    }

    public static String getMessage(String message, Object... args) {
        return messageSource.getMessage(message, args, message, LocaleContextHolder.getLocale());
    }

    public static String getMessageByLanguage(String message, String language) {
        Locale locale = StringUtils.isNotBlank(language)
                ? LanguageEnum.getLocale(language)
                : LocaleContextHolder.getLocale();
        Object[] args = new Object[0];
        return messageSource.getMessage(message, args, message, locale);
    }

    public static String getMessage(String message, Object[] args, String defaultMsg, String language) {
        try {
            Locale locale = StringUtils.isNotBlank(language)
                    ? LanguageEnum.getLocale(language)
                    : LocaleContextHolder.getLocale();
            return messageSource.getMessage(message, args, defaultMsg, locale);
        } catch (Exception ex) {
            return defaultMsg;
        }
    }
}
