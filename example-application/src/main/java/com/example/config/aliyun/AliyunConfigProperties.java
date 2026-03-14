package com.example.config.aliyun;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 阿里云配置
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/02
 */
@Data
@Component
@ConfigurationProperties(prefix = "aliyun")
public class AliyunConfigProperties {
    private OssConfig oss;
    private FacebodyConfig facebody;

    @Data
    public static class OssConfig {
        private String accessKeyId;
        private String accessKeySecret;
        private String endpoint;
        private String bucket;
        private String host;
    }

    @Data
    public static class FacebodyConfig {
        private String accessKeyId;
        private String accessKeySecret;
        private String db;
        private String endpoint;
    }
}
