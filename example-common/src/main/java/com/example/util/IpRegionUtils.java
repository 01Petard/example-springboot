package com.example.util;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.lionsoul.ip2region.xdb.Searcher;
import org.springframework.stereotype.Component;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.stream.Collectors;

/**
 * IpRegionUtils
 * @author zexiao.huang
 * @since 2025-07-23 10:24:31
 */
@Component
@Slf4j
public class IpRegionUtils {

    private static Searcher IP_SEARCHER;

    static {
        try {
            // 你的 .xdb 文件路径，比如放在 resources 目录下
            String dbPath = "src/main/resources/ip2region.xdb";

            // 读取 db 文件为 byte[]
            byte[] dbBinStr = Files.readAllBytes(Paths.get(dbPath));
            IP_SEARCHER = Searcher.newWithBuffer(dbBinStr);
        } catch (Exception e) {
            log.error("初始化失败打印异常", e);
        }
    }


    /**
     * 查询 IP 所在地（格式：国家|区域|省份|城市|ISP），自动清洗掉为 "0" 的字段
     * @param ipStr IP地址（如："1.94.147.176"）
     * @return 返回结果例：河南省|洛阳市|洛龙区 或 中国|上海|阿里云（已去除无效字段）
     */
    public static String getRegion(String ipStr) {
        if (IP_SEARCHER == null) {
            throw new IllegalStateException("IP_SEARCHER 未初始化，请检查 ip2region.xdb 加载是否成功");
        }

        try {
            if (ipStr == null || ipStr.trim().isEmpty()) {
                return "";
            }

            ipStr = ipStr.trim();
            String raw = IP_SEARCHER.search(ipStr);
            return cleanRegion(raw);
        } catch (Exception e) {
            log.error("解析ip地址出错：{}", ipStr, e);
            return "非公网IP";
        }
    }

    /**
     * 清洗 ip2region 的查询结果，去除为 "0" 的字段
     * @param raw 原始地区信息（例如：中国|0|北京|北京市|鹏博士）
     * @return 清洗后的地区信息（例如：中国|北京|北京市|鹏博士）
     */
    private static String cleanRegion(String raw) {
        if (raw == null || StringUtils.isBlank(raw)) {
            return "";
        }
        String[] parts = raw.split("\\|");
        return Arrays.stream(parts)
                .filter(part -> part != null && !"0".equals(part.trim()) && !part.trim().isEmpty())
                .collect(Collectors.joining("|"));
    }

}
