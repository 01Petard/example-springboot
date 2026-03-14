package com.example.service;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import top.continew.starter.core.exception.BusinessException;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

/**
 * 网络相关服务
 * 
 * @author zexiao.huang
 * @since 2025/11/22 18:44
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class NetService {

    /**
     * 测速下载速率
     * 
     * @param sizeMB 下载文件大小，单位MB
     * @param response HTTP响应
     * @throws IOException IO异常
     */
    public void downloadSpeedTest(int sizeMB, HttpServletResponse response) throws IOException {
        if (sizeMB <= 0 || sizeMB > 20) {
            throw new BusinessException("请求流量过大");
        }
        long sizeBytes = (long) sizeMB * 1024 * 1024;

        // 设置响应头
        response.setContentType("application/octet-stream");
        response.setHeader("Content-Disposition", "attachment; filename=\"speedtest.bin\"");
        response.setHeader("Content-Length", String.valueOf(sizeBytes));

        // 流式写入输出流，避免一次性生成大数组
        try (ServletOutputStream out = response.getOutputStream()) {
            // 1MB缓冲区
            byte[] buffer = new byte[1024 * 1024];
            for (int i = 0; i < buffer.length; i++) {
                buffer[i] = (byte) (i % 256);
            }

            long bytesSent = 0;
            while (bytesSent < sizeBytes) {
                int toWrite = (int) Math.min(buffer.length, sizeBytes - bytesSent);
                out.write(buffer, 0, toWrite);
                out.flush();
                bytesSent += toWrite;
            }
        }
    }

    /**
     * 测试上传速率
     * 
     * @param file 上传的文件
     * @param request HTTP请求
     * @return 上传速率测试响应
     */
    public UploadSpeedTestResp uploadSpeedTest(MultipartFile file, HttpServletRequest request) {
        // 记录开始时间
        long startTime = System.currentTimeMillis();

        // 验证文件
        if (file.isEmpty()) {
            throw new BusinessException("上传文件不能为空");
        }

        long fileSize = file.getSize();
        if (fileSize <= 0) {
            throw new BusinessException("文件大小无效");
        }

        try {
            // 读取文件内容（这里只是简单读取，实际项目中可能需要处理文件）
            file.getBytes();

            // 记录结束时间
            long endTime = System.currentTimeMillis();
            long uploadTimeMs = endTime - startTime;

            // 计算上传速率
            long uploadSpeedBytesPerSecond = uploadTimeMs > 0 ? (fileSize * 1000) / uploadTimeMs : 0;

            // 转换为MB/s
            BigDecimal fileSizeMB = BigDecimal.valueOf(fileSize)
                    .divide(BigDecimal.valueOf(1024 * 1024), 2, RoundingMode.HALF_UP);
            BigDecimal uploadTimeSeconds = BigDecimal.valueOf(uploadTimeMs)
                    .divide(BigDecimal.valueOf(1000), 3, RoundingMode.HALF_UP);
            BigDecimal uploadSpeedMBPerSecond = uploadTimeSeconds.compareTo(BigDecimal.ZERO) > 0
                    ? fileSizeMB.divide(uploadTimeSeconds, 2, RoundingMode.HALF_UP)
                    : BigDecimal.ZERO;

            // 转换为Mbps (1 MB/s = 8 Mbps)
            BigDecimal uploadSpeedMbps = uploadSpeedMBPerSecond.multiply(BigDecimal.valueOf(8))
                    .setScale(2, RoundingMode.HALF_UP);

            // 获取客户端信息
            String clientIp = getClientIpAddress(request);
            String userAgent = request.getHeader("User-Agent");

            // 构建响应
            UploadSpeedTestResp response = UploadSpeedTestResp.builder()
                    .fileSizeBytes(fileSize)
                    .fileSizeMB(fileSizeMB)
                    .uploadTimeMs(uploadTimeMs)
                    .uploadSpeedBytesPerSecond(uploadSpeedBytesPerSecond)
                    .uploadSpeedMBPerSecond(uploadSpeedMBPerSecond)
                    .uploadSpeedMbps(uploadSpeedMbps)
                    .timestamp(LocalDateTime.now().toEpochSecond(ZoneOffset.of("+8")))
                    .clientIp(clientIp)
                    .userAgent(userAgent)
                    .build();

            log.info("上传速率测试完成 - 文件大小: {}MB, 耗时: {}ms, 速率: {}MB/s ({}Mbps), 客户端IP: {}",
                    fileSizeMB, uploadTimeMs, uploadSpeedMBPerSecond, uploadSpeedMbps, clientIp);

            return response;

        } catch (IOException e) {
            log.error("处理上传文件时发生错误", e);
            throw new BusinessException("处理上传文件失败: " + e.getMessage());
        }
    }

    /**
     * 获取客户端真实IP地址
     * 
     * @param request HTTP请求
     * @return 客户端IP地址
     */
    public String getClientIpAddress(HttpServletRequest request) {
        String xForwardedFor = request.getHeader("X-Forwarded-For");
        if (xForwardedFor != null && !xForwardedFor.isEmpty() && !"unknown".equalsIgnoreCase(xForwardedFor)) {
            return xForwardedFor.split(",")[0].trim();
        }

        String xRealIp = request.getHeader("X-Real-IP");
        if (xRealIp != null && !xRealIp.isEmpty() && !"unknown".equalsIgnoreCase(xRealIp)) {
            return xRealIp;
        }

        return request.getRemoteAddr();
    }

    @Builder
    @Schema(description = "上传速率测试响应")
    public static class UploadSpeedTestResp {

        @Schema(description = "文件大小（字节）")
        private Long fileSizeBytes;

        @Schema(description = "文件大小（MB）")
        private BigDecimal fileSizeMB;

        @Schema(description = "上传耗时（毫秒）")
        private Long uploadTimeMs;

        @Schema(description = "上传速率（字节/秒）")
        private Long uploadSpeedBytesPerSecond;

        @Schema(description = "上传速率（MB/秒）")
        private BigDecimal uploadSpeedMBPerSecond;

        @Schema(description = "上传速率（Mbps）")
        private BigDecimal uploadSpeedMbps;

        @Schema(description = "测试时间戳")
        private Long timestamp;

        @Schema(description = "客户端IP")
        private String clientIp;

        @Schema(description = "用户代理")
        private String userAgent;
    }
}
