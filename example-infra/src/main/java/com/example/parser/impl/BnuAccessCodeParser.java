package com.example.parser.impl;

import com.example.enums.GenderEnum;
import com.example.parser.AbstractAccessCodeParser;
import com.example.parser.AccessCodeParseResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * BNU机构检测码解析器
 * 支持格式：airdoc:bnu-检测码-性别-年龄
 * 示例：airdoc:bnu-2299-0-23
 * 
 * @author huangzexiao
 * @since 2025-01-15
 */
@Component
@Slf4j
public class BnuAccessCodeParser extends AbstractAccessCodeParser {
    
    private static final String BNU_PREFIX = "airdoc:bnu";
    
    @Override
    public String getParserType() {
        return "bnu-custom";
    }
    
    @Override
    public String getInstitutionCode() {
        return "bnu";
    }
    
    @Override
    public boolean supports(String accessCode) {
        return accessCode.startsWith(BNU_PREFIX);
    }
    
    @Override
    protected AccessCodeParseResult doParse(String accessCode) {
        AccessCodeParseResult result = createResult(accessCode);
        
        // 解析格式：airdoc:bnu-2299-0-23
        String[] parts = accessCode.split("-");
        if (parts.length != 4) {
            throw new IllegalArgumentException("BNU检测码格式错误，应为：airdoc:bnu-检测码-性别-年龄");
        }
        
        try {
            // 提取检测码
            String extractedCode = parts[1];
            result.setAccessCode(extractedCode);
            
            // 提取性别
            int genderCode = Integer.parseInt(parts[2]);
            GenderEnum gender = switch (genderCode) {
                case 0 -> GenderEnum.FEMALE;
                case 1 -> GenderEnum.MALE;
                default -> throw new IllegalArgumentException("BNU性别代码无效，应为0（女）或1（男）");
            };
            result.setGender(gender);
            
            // 提取年龄
            int age = Integer.parseInt(parts[3]);
            if (age < 0 || age > 150) {
                throw new IllegalArgumentException("BNU年龄无效，应在0-150之间");
            }
            result.setAge(age);
            
            // 设置其他属性
            result.setCustomFormat(true);
            result.setNeedCreatePatient(true);
            result.setName("BNU用户_" + extractedCode);
            
            log.info("解析BNU检测码成功：检测码={}, 性别={}, 年龄={}", 
                extractedCode, gender.getDescription(), age);
            
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("BNU检测码格式错误，性别和年龄必须是数字");
        }
        
        return result;
    }
    
    @Override
    public int getPriority() {
        return 100; // 较高优先级
    }
    
    @Override
    public String getDescription() {
        return "BNU机构自定义格式解析器";
    }
}

