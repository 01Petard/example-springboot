package com.example.parser.impl;

import com.example.enums.GenderEnum;
import com.example.parser.AbstractAccessCodeParser;
import com.example.parser.AccessCodeParseResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 示例：其他机构检测码解析器
 * 支持格式：ORG-检测码-姓名-性别-年龄-手机号
 * 示例：ORG-12345-张三-M-25-13800138000
 * 
 * 这个示例展示了如何为其他机构实现自定义解析器
 * 
 * @author huangzexiao
 * @since 2025-01-15
 */
@Component
@Slf4j
public class OtherOrgAccessCodeParser extends AbstractAccessCodeParser {
    
    private static final String OTHER_ORG_PREFIX = "ORG-";
    private static final Pattern OTHER_ORG_PATTERN = Pattern.compile(
        "^ORG-(\\d+)-([^-]+)-([MF])-(\\d+)-([0-9]{11})$"
    );
    
    @Override
    public String getParserType() {
        return "other-org-custom";
    }
    
    @Override
    public String getInstitutionCode() {
        return "other-org";
    }
    
    @Override
    public boolean supports(String accessCode) {
        return accessCode.startsWith(OTHER_ORG_PREFIX) && 
               OTHER_ORG_PATTERN.matcher(accessCode).matches();
    }
    
    @Override
    protected AccessCodeParseResult doParse(String accessCode) {
        AccessCodeParseResult result = createResult(accessCode);
        
        Matcher matcher = OTHER_ORG_PATTERN.matcher(accessCode);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("其他机构检测码格式错误");
        }
        
        try {
            // 提取各个字段
            String extractedCode = matcher.group(1);
            String name = matcher.group(2);
            String genderStr = matcher.group(3);
            int age = Integer.parseInt(matcher.group(4));
            String phone = matcher.group(5);
            
            // 设置解析结果
            result.setAccessCode(extractedCode);
            result.setName(name);
            result.setAge(age);
            result.setPhone(phone);
            
            // 转换性别
            GenderEnum gender = switch (genderStr) {
                case "M" -> GenderEnum.MALE;
                case "F" -> GenderEnum.FEMALE;
                default -> throw new IllegalArgumentException("性别代码无效，应为M（男）或F（女）");
            };
            result.setGender(gender);
            
            // 设置其他属性
            result.setCustomFormat(true);
            result.setNeedCreatePatient(true);
            
            // 添加扩展信息
            result.getExtraInfo().put("orgType", "other-org");
            result.getExtraInfo().put("originalFormat", accessCode);
            
            log.info("解析其他机构检测码成功：检测码={}, 姓名={}, 性别={}, 年龄={}, 手机={}", 
                extractedCode, name, gender.getDescription(), age, phone);
            
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("其他机构检测码格式错误，年龄必须是数字");
        }
        
        return result;
    }
    
    @Override
    public int getPriority() {
        return 200; // 中等优先级
    }
    
    @Override
    public String getDescription() {
        return "其他机构自定义格式解析器";
    }
}

