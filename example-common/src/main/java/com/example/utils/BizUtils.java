package com.example.utils;

import cn.hutool.core.lang.Validator;
import lombok.extern.slf4j.Slf4j;

/**
 * 业务相关
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2024/03/13
 */
@Slf4j
public class BizUtils {
    /**
     * 复姓（两字）,国内现存81个。末尾添加三字以上的部分满姓
     */
    private static final String[] SURNAME_NOW = {"欧阳", "太史", "端木", "上官", "司马", "东方", "独孤", "南宫", "万俟", "闻人", "夏侯", "诸葛", "尉迟", "公羊", "赫连", "澹台", "皇甫", "宗政", "濮阳", "公冶", "太叔", "申屠", "公孙", "慕容", "仲孙", "钟离", "长孙", "宇文", "司徒", "鲜于", "司空", "闾丘", "子车", "亓官", "司寇", "巫马", "公西", "颛孙", "壤驷", "公良", "漆雕", "乐正", "宰父", "谷梁", "拓跋", "夹谷", "轩辕", "令狐", "段干", "百里", "呼延", "东郭", "南门", "羊舌", "微生", "公户", "公玉", "公仪", "梁丘", "公仲", "公上", "公门", "公山", "公坚", "左丘", "公伯", "西门", "公祖", "第五", "公乘", "贯丘", "公皙", "南荣", "东里", "东宫", "仲长", "子书", "子桑", "即墨", "达奚", "褚师", "萨嘛喇", "赫舍里", "萨克达", "钮祜禄", "他塔喇", "喜塔腊", "库雅喇", "瓜尔佳", "舒穆禄", "索绰络", "叶赫那拉", "依尔觉罗", "额尔德特", "讷殷富察", "叶赫那兰", "爱新觉罗", "依尔根觉罗"};
    private static final double DEFAULT_MAJORITY_RATIO = 0.66;

    private BizUtils() {
        throw new IllegalStateException("Utility class cannot be instantiated.");
    }

    /**
     * 获取中文名字中的姓氏
     *
     * @param fullName 中文名字
     * @return 姓氏
     */
    public static String getSurname(String fullName) {
        String surname = null;
        if (Validator.isChineseName(fullName)) {
            surname = fullName.substring(0, 1);
            for (String s : SURNAME_NOW) {
                if (fullName.startsWith(s)) {
                    surname = fullName.substring(0, s.length());
                    break;
                }
            }
        }
        return surname;
    }

}
