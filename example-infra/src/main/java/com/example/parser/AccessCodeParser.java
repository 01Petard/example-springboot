package com.example.parser;

/**
 * 检测码解析器接口
 * 
 * @author huangzexiao
 * @since 2025-01-15
 */
public interface AccessCodeParser {
    
    /**
     * 获取解析器类型
     * 
     * @return 解析器类型标识
     */
    String getParserType();
    
    /**
     * 获取机构标识
     * 
     * @return 机构标识
     */
    String getInstitutionCode();
    
    /**
     * 检查是否支持该检测码格式
     * 
     * @param accessCode 检测码
     * @return 是否支持
     */
    boolean supports(String accessCode);
    
    /**
     * 解析检测码
     * 
     * @param accessCode 检测码
     * @return 解析结果
     * @throws IllegalArgumentException 解析失败时抛出
     */
    AccessCodeParseResult parse(String accessCode) throws IllegalArgumentException;
    
    /**
     * 获取解析器优先级（数字越小优先级越高）
     * 
     * @return 优先级
     */
    default int getPriority() {
        return 100;
    }
    
    /**
     * 获取解析器描述
     * 
     * @return 描述信息
     */
    default String getDescription() {
        return getParserType() + " (" + getInstitutionCode() + ")";
    }
}

