package com.example.parser.impl;

import com.example.parser.AbstractAccessCodeParser;
import com.example.parser.AccessCodeParseResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.regex.Pattern;

/**
 * 默认数字格式检测码解析器
 * 支持格式：纯数字检测码（5-15位，非0开头）
 * 
 * @author huangzexiao
 * @since 2025-01-15
 */
@Component
@Slf4j
public class DefaultNumericParser extends AbstractAccessCodeParser {
    
    private static final Pattern NUMERIC_PATTERN = Pattern.compile("^[1-9]\\d{4,14}$");
    
    @Override
    public String getParserType() {
        return "default-numeric";
    }
    
    @Override
    public String getInstitutionCode() {
        return "default";
    }
    
    @Override
    public boolean supports(String accessCode) {
        return NUMERIC_PATTERN.matcher(accessCode).matches();
    }
    
    @Override
    protected AccessCodeParseResult doParse(String accessCode) {
        AccessCodeParseResult result = createResult(accessCode);
        result.setAccessCode(accessCode);
        result.setCustomFormat(false);
        result.setNeedCreatePatient(false);
        
        log.info("解析默认数字格式检测码: {}", accessCode);
        return result;
    }
    
    @Override
    public int getPriority() {
        return 1000; // 最低优先级，作为兜底解析器
    }
    
    @Override
    public String getDescription() {
        return "默认数字格式解析器";
    }
}

