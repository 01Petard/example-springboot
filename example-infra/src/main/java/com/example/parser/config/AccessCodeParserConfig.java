package com.example.parser.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * 检测码解析器配置
 * 
 * @author huangzexiao
 * @since 2025-01-15
 */
@Data
@Component
@ConfigurationProperties(prefix = "mpd.access-code-parser")
public class AccessCodeParserConfig {
    
    /**
     * 是否启用解析器工厂
     */
    private boolean enabled = true;
    
    /**
     * 是否启用默认数字格式解析器
     */
    private boolean enableDefaultNumeric = true;
    
    /**
     * 是否启用BNU解析器
     */
    private boolean enableBnuParser = true;
    
    /**
     * 是否启用其他机构解析器
     */
    private boolean enableOtherOrgParser = false;
    
    /**
     * 解析器优先级配置
     */
    private Map<String, Integer> priorities;
    
    /**
     * 机构特定配置
     */
    private Map<String, InstitutionConfig> institutions;
    
    @Data
    public static class InstitutionConfig {
        /**
         * 机构名称
         */
        private String name;
        
        /**
         * 是否启用
         */
        private boolean enabled = true;
        
        /**
         * 优先级
         */
        private Integer priority;
        
        /**
         * 自定义配置
         */
        private Map<String, Object> customConfig;
    }
}

