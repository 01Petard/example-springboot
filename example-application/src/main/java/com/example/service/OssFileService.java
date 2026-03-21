package com.example.service;

import com.example.model.internal.response.FileTargetResp;

import java.io.InputStream;
import java.util.Map;

/**
 * 文件服务
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/02
 */
public interface OssFileService {
    /**
     * 上传文件
     *
     * @param fileTargetResponse 上传的业务信息
     * @param inputStream        上传的文件
     * @param userMetadata       自定义meta信息
     * @return 上传成功后的文件url
     */
    String uploadFile(FileTargetResp fileTargetResponse, InputStream inputStream, Map<String, String> userMetadata);
}
