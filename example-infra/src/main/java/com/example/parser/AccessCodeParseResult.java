package com.example.parser;

import com.example.enums.GenderEnum;
import lombok.Data;

/**
 * 检测码解析结果
 * 
 * @author huangzexiao
 * @since 2025-01-15
 */
@Data
public class AccessCodeParseResult {
    
    /**
     * 原始检测码
     */
    private String originalCode;
    
    /**
     * 解析后的检测码（用于后续检测）
     */
    private String accessCode;
    
    /**
     * 机构标识
     */
    private String institutionCode;
    
    /**
     * 解析器类型
     */
    private String parserType;
    
    /**
     * 是否为自定义格式
     */
    private boolean customFormat;
    
    /**
     * 性别信息
     */
    private GenderEnum gender;
    
    /**
     * 年龄信息
     */
    private Integer age;
    
    /**
     * 姓名信息
     */
    private String name;
    
    /**
     * 手机号
     */
    private String phone;
    
    /**
     * 其他扩展信息
     */
    private java.util.Map<String, Object> extraInfo;
    
    /**
     * 是否需要创建患者信息
     */
    private boolean needCreatePatient;
    
    public AccessCodeParseResult(String originalCode) {
        this.originalCode = originalCode;
        this.extraInfo = new java.util.HashMap<>();
    }
}

