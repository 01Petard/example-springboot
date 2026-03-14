package com.example.parser;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 检测码解析器工厂
 * 负责管理和调度各种检测码解析器
 * 
 * @author huangzexiao
 * @since 2025-01-15
 */
@Service
@Slf4j
public class AccessCodeParserFactory {
    
    @Autowired
    private List<AccessCodeParser> parsers;
    
    /**
     * 解析器缓存，按优先级排序
     */
    private List<AccessCodeParser> sortedParsers;
    
    /**
     * 解析器注册表，按机构代码索引
     */
    private Map<String, AccessCodeParser> parserRegistry;
    
    @PostConstruct
    public void init() {
        log.info("初始化检测码解析器工厂，发现 {} 个解析器", parsers.size());
        
        // 按优先级排序
        sortedParsers = new ArrayList<>(parsers);
        sortedParsers.sort(Comparator.comparingInt(AccessCodeParser::getPriority));
        
        // 构建注册表
        parserRegistry = new ConcurrentHashMap<>();
        for (AccessCodeParser parser : parsers) {
            parserRegistry.put(parser.getInstitutionCode(), parser);
            log.info("注册解析器: {} - {}", parser.getInstitutionCode(), parser.getDescription());
        }
        
        log.info("检测码解析器工厂初始化完成");
    }
    
    /**
     * 解析检测码
     * 按优先级顺序尝试各个解析器，直到找到支持的解析器
     * 
     * @param accessCode 检测码
     * @return 解析结果
     * @throws IllegalArgumentException 没有找到支持的解析器时抛出
     */
    public AccessCodeParseResult parse(String accessCode) {
        if (accessCode == null || accessCode.trim().isEmpty()) {
            throw new IllegalArgumentException("检测码不能为空");
        }
        
        String trimmedCode = accessCode.trim();
        log.info("开始解析检测码: {}", trimmedCode);
        
        // 按优先级顺序尝试各个解析器
        for (AccessCodeParser parser : sortedParsers) {
            if (parser.supports(trimmedCode)) {
                log.info("使用解析器 {} 解析检测码: {}", parser.getDescription(), trimmedCode);
                return parser.parse(trimmedCode);
            }
        }
        
        // 没有找到支持的解析器
        String errorMsg = String.format("不支持的检测码格式: %s，支持的解析器: %s", 
            trimmedCode, getSupportedParsers());
        log.error(errorMsg);
        throw new IllegalArgumentException(errorMsg);
    }
    
    /**
     * 根据机构代码获取解析器
     * 
     * @param institutionCode 机构代码
     * @return 解析器，如果不存在返回null
     */
    public AccessCodeParser getParser(String institutionCode) {
        return parserRegistry.get(institutionCode);
    }
    
    /**
     * 获取所有注册的解析器
     * 
     * @return 解析器列表
     */
    public List<AccessCodeParser> getAllParsers() {
        return new ArrayList<>(sortedParsers);
    }
    
    /**
     * 获取支持的解析器描述
     * 
     * @return 解析器描述列表
     */
    public List<String> getSupportedParsers() {
        return sortedParsers.stream()
                .map(AccessCodeParser::getDescription)
                .toList();
    }
    
    /**
     * 检查是否支持某个检测码格式
     * 
     * @param accessCode 检测码
     * @return 是否支持
     */
    public boolean supports(String accessCode) {
        if (accessCode == null || accessCode.trim().isEmpty()) {
            return false;
        }
        
        String trimmedCode = accessCode.trim();
        return sortedParsers.stream()
                .anyMatch(parser -> parser.supports(trimmedCode));
    }
    
    /**
     * 动态注册解析器（运行时添加）
     * 
     * @param parser 解析器
     */
    public void registerParser(AccessCodeParser parser) {
        log.info("动态注册解析器: {} - {}", parser.getInstitutionCode(), parser.getDescription());
        
        // 添加到注册表
        parserRegistry.put(parser.getInstitutionCode(), parser);
        
        // 重新排序
        sortedParsers.add(parser);
        sortedParsers.sort(Comparator.comparingInt(AccessCodeParser::getPriority));
        
        log.info("解析器注册完成，当前共有 {} 个解析器", sortedParsers.size());
    }
    
    /**
     * 动态移除解析器
     * 
     * @param institutionCode 机构代码
     */
    public void unregisterParser(String institutionCode) {
        AccessCodeParser parser = parserRegistry.remove(institutionCode);
        if (parser != null) {
            sortedParsers.remove(parser);
            log.info("移除解析器: {} - {}", institutionCode, parser.getDescription());
        }
    }
}

