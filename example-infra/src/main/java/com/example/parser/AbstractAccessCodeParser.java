package com.example.parser;

import lombok.extern.slf4j.Slf4j;

/**
 * 检测码解析器抽象基类
 * 
 * @author huangzexiao
 * @since 2025-01-15
 */
@Slf4j
public abstract class AbstractAccessCodeParser implements AccessCodeParser {
    
    @Override
    public AccessCodeParseResult parse(String accessCode) throws IllegalArgumentException {
        if (accessCode == null || accessCode.trim().isEmpty()) {
            throw new IllegalArgumentException("检测码不能为空");
        }
        
        String trimmedCode = accessCode.trim();
        
        if (!supports(trimmedCode)) {
            throw new IllegalArgumentException("不支持的检测码格式: " + trimmedCode);
        }
        
        try {
            log.info("使用解析器 {} 解析检测码: {}", getDescription(), trimmedCode);
            AccessCodeParseResult result = doParse(trimmedCode);
            log.info("检测码解析成功: {} -> {}", trimmedCode, result);
            return result;
        } catch (Exception e) {
            log.error("检测码解析失败: {} - {}", trimmedCode, e.getMessage(), e);
            throw new IllegalArgumentException("检测码解析失败: " + e.getMessage(), e);
        }
    }
    
    /**
     * 具体的解析逻辑，由子类实现
     * 
     * @param accessCode 检测码
     * @return 解析结果
     */
    protected abstract AccessCodeParseResult doParse(String accessCode);
    
    /**
     * 创建解析结果
     * 
     * @param accessCode 检测码
     * @return 解析结果
     */
    protected AccessCodeParseResult createResult(String accessCode) {
        AccessCodeParseResult result = new AccessCodeParseResult(accessCode);
        result.setInstitutionCode(getInstitutionCode());
        result.setParserType(getParserType());
        return result;
    }
}

