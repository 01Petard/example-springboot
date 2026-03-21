package com.example.service.impl;

import cn.hutool.core.text.CharSequenceUtil;
import com.example.config.aliyun.AliyunConfigProperties;
import com.example.model.internal.response.FileTargetResp;
import com.example.service.OssFileService;
import com.aliyun.oss.OSS;
import com.aliyun.oss.model.ObjectMetadata;
import com.aliyun.oss.model.PutObjectRequest;
import com.aliyun.oss.model.PutObjectResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import top.continew.starter.core.exception.BusinessException;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/**
 * 文件服务
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/02
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class OssFileServiceImpl implements OssFileService {

    private static final Integer STATUS_CODE_SUCCESS = 200;
    private static final Map<String, String> CONTENT_TYPE_MAP = new HashMap<>();

    static {
        CONTENT_TYPE_MAP.put("bmp", "image/bmp");
        CONTENT_TYPE_MAP.put("gif", "image/gif");
        CONTENT_TYPE_MAP.put("jpeg", "image/jpg");
        CONTENT_TYPE_MAP.put("jpg", "image/jpg");
        CONTENT_TYPE_MAP.put("png", "image/jpg");
        CONTENT_TYPE_MAP.put("html", "text/html");
        CONTENT_TYPE_MAP.put("txt", "text/plain");
        CONTENT_TYPE_MAP.put("vsd", "application/vnd.visio");
        CONTENT_TYPE_MAP.put("pptx", "application/vnd.ms-powerpoint");
        CONTENT_TYPE_MAP.put("ppt", "application/vnd.ms-powerpoint");
        CONTENT_TYPE_MAP.put("docx", "application/msword");
        CONTENT_TYPE_MAP.put("doc", "application/msword");
        CONTENT_TYPE_MAP.put("xml", "text/xml");
    }

    private final AliyunConfigProperties aliyunConfig;
    private final OSS ossClient;

    @Override
    public String uploadFile(FileTargetResp fileTargetResponse, InputStream inputStream, Map<String, String> userMetadata) {
        String target = CharSequenceUtil.format("{}/{}.{}", fileTargetResponse.getFullPath(), fileTargetResponse.getFileName(), fileTargetResponse.getExt());
        try {
            PutObjectRequest request = new PutObjectRequest(aliyunConfig.getOss().getBucket(), target, inputStream);
            request.setProcess("true");

            String contentType = CONTENT_TYPE_MAP.getOrDefault(fileTargetResponse.getExt().toLowerCase(), null);
            if (StringUtils.isNotBlank(contentType)) {
                ObjectMetadata metadata = new ObjectMetadata();
                metadata.setContentType(contentType);
                metadata.setUserMetadata(userMetadata);
                request.setMetadata(metadata);
            }

            PutObjectResult result = ossClient.putObject(request);
            if (result.getResponse().getStatusCode() != STATUS_CODE_SUCCESS) {
                log.error("Failed to upload file. StatusCode: {}, Error: {}", result.getResponse().getStatusCode(), result.getResponse().getErrorResponseAsString());
                throw new BusinessException(result.getResponse().getErrorResponseAsString());
            }

            return aliyunConfig.getOss().getHost() + "/" + target;
        } catch (Exception e) {
            log.error("Failed to upload file: {}", e.getMessage(), e);
            throw new BusinessException("Failed to upload file: " + e.getMessage());
        }
    }
}
