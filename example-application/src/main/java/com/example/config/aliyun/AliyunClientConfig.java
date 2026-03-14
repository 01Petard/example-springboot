package com.example.config.aliyun;

import com.aliyun.facebody20191230.Client;
import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 阿里云oss配置
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/02
 */
@Configuration
public class AliyunClientConfig {
    private final AliyunConfigProperties aliyunConfigProperties;

    public AliyunClientConfig(AliyunConfigProperties aliyunConfigProperties) {
        this.aliyunConfigProperties = aliyunConfigProperties;
    }

    @Bean
    public OSS ossClient() {
        return new OSSClientBuilder()
                .build(
                        aliyunConfigProperties.getOss().getEndpoint(),
                        aliyunConfigProperties.getOss().getAccessKeyId(),
                        aliyunConfigProperties.getOss().getAccessKeySecret()
                );
    }

    @Bean
    public Client facebodyClient() throws Exception {
        com.aliyun.teaopenapi.models.Config config = new com.aliyun.teaopenapi.models.Config()
                .setAccessKeyId(aliyunConfigProperties.getFacebody().getAccessKeyId())
                .setAccessKeySecret(aliyunConfigProperties.getFacebody().getAccessKeySecret())
                .setEndpoint(aliyunConfigProperties.getFacebody().getEndpoint());

        return new Client(config);
    }
}
