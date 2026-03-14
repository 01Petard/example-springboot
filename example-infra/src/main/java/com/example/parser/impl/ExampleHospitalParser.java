package com.example.parser.impl;

import com.example.enums.GenderEnum;
import com.example.parser.AccessCodeParseResult;
import com.example.parser.AbstractAccessCodeParser;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * 示例：如何为新的机构实现检测码解析器
 * 
 * 假设新机构"ABC医院"需要支持格式：ABC-检测码-姓名-性别-年龄
 * 示例：ABC-12345-张三-M-25
 * 
 * 实现步骤：
 * 1. 继承 AbstractAccessCodeParser
 * 2. 实现必要的方法
 * 3. 添加 @Component 注解让Spring自动注册
 * 
 * @author huangzexiao
 * @since 2025-01-15
 */
@Component
@Slf4j
public class ExampleHospitalParser extends AbstractAccessCodeParser {
    
    private static final String ABC_PREFIX = "ABC-";
    
    @Override
    public String getParserType() {
        return "abc-hospital";
    }
    
    @Override
    public String getInstitutionCode() {
        return "abc-hospital";
    }
    
    @Override
    public boolean supports(String accessCode) {
        return accessCode.startsWith(ABC_PREFIX) && accessCode.split("-").length == 5;
    }
    
    @Override
    protected AccessCodeParseResult doParse(String accessCode) {
        AccessCodeParseResult result = createResult(accessCode);
        
        // 解析格式：ABC-12345-张三-M-25
        String[] parts = accessCode.split("-");
        
        try {
            // 提取各个字段
            String extractedCode = parts[1];
            String name = parts[2];
            String genderStr = parts[3];
            int age = Integer.parseInt(parts[4]);
            
            // 设置解析结果
            result.setAccessCode(extractedCode);
            result.setName(name);
            result.setAge(age);
            
            // 转换性别
            if ("M".equals(genderStr)) {
                result.setGender(GenderEnum.MALE);
            } else if ("F".equals(genderStr)) {
                result.setGender(GenderEnum.FEMALE);
            } else {
                throw new IllegalArgumentException("性别代码无效，应为M（男）或F（女）");
            }
            
            // 设置其他属性
            result.setCustomFormat(true);
            result.setNeedCreatePatient(true);
            
            // 添加扩展信息
            result.getExtraInfo().put("hospitalName", "ABC医院");
            result.getExtraInfo().put("originalFormat", accessCode);
            
            log.info("解析ABC医院检测码成功：检测码={}, 姓名={}, 性别={}, 年龄={}", 
                extractedCode, name, genderStr, age);
            
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("ABC医院检测码格式错误，年龄必须是数字");
        }
        
        return result;
    }
    
    @Override
    public int getPriority() {
        return 150; // 优先级设置
    }
    
    @Override
    public String getDescription() {
        return "ABC医院自定义格式解析器";
    }
}
