package com.example.utils;

import com.example.enums.GenderEnum;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

/**
 * 检测码解析工具类
 * 
 * @author huangzexiao
 * @since 2025-01-15
 */
@Slf4j
public class AccessCodeParser {
    
    /**
     * 检测码前缀
     */
    public static final String AIRDOC_BNU_PREFIX = "airdoc:bnu";
    
    /**
     * 检测码解析结果
     */
    @Data
    public static class ParsedAccessCode {
        private String prefix;
        private String accessCode;
        private GenderEnum gender;
        private Integer age;
        private boolean customFormat;
    }
    
    /**
     * 解析检测码
     * 格式：airdoc:bnu-S2299-0-23
     * 其中：airdoc:bnu 是前缀，2299 是检测码，0/1 是性别（0-女，1-男），23 是年龄
     * 
     * @param inputCode 输入的检测码
     * @return 解析结果
     */
    public static ParsedAccessCode parse(String inputCode) {
        ParsedAccessCode result = new ParsedAccessCode();
        
        if (inputCode == null || inputCode.trim().isEmpty()) {
            throw new IllegalArgumentException("检测码不能为空");
        }
        
        String trimmedCode = inputCode.trim();
        
        // 检查是否是自定义格式
        if (trimmedCode.startsWith(AIRDOC_BNU_PREFIX)) {
            result.setCustomFormat(true);
            result.setPrefix(AIRDOC_BNU_PREFIX);
            
            // 解析格式：airdoc:bnu-S2299-0-23
            String[] parts = trimmedCode.split("-");
            if (parts.length != 4) {
                throw new IllegalArgumentException("自定义检测码格式错误，应为：airdoc:bnu-检测码-性别-年龄");
            }
            
            try {
                // 提取检测码
                result.setAccessCode(parts[1]);
                
                // 提取性别
                int genderCode = Integer.parseInt(parts[2]);
                if (genderCode == 0) {
                    result.setGender(GenderEnum.FEMALE);
                } else if (genderCode == 1) {
                    result.setGender(GenderEnum.MALE);
                } else {
                    throw new IllegalArgumentException("性别代码无效，应为0（女）或1（男）");
                }
                
                // 提取年龄
                int age = Integer.parseInt(parts[3]);
                if (age < 0 || age > 150) {
                    throw new IllegalArgumentException("年龄无效，应在0-150之间");
                }
                result.setAge(age);
                
                log.info("解析自定义检测码成功：{} -> 检测码:{}, 性别:{}, 年龄:{}", 
                    trimmedCode, result.getAccessCode(), result.getGender().getDescription(), result.getAge());
                
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("检测码格式错误，性别和年龄必须是数字");
            }
            
        } else {
            // 默认格式，直接使用原检测码
            result.setCustomFormat(false);
            result.setAccessCode(trimmedCode);
            result.setGender(null);
            result.setAge(null);
            
            log.info("使用默认检测码格式：{}", trimmedCode);
        }
        
        return result;
    }
    
    /**
     * 验证检测码格式是否正确
     * 
     * @param inputCode 输入的检测码
     * @return 是否为有效格式
     */
    public static boolean isValidFormat(String inputCode) {
        try {
            parse(inputCode);
            return true;
        } catch (Exception e) {
            log.warn("检测码格式验证失败：{} - {}", inputCode, e.getMessage());
            return false;
        }
    }
}
