package com.example.controller;

import cn.dev33.satoken.annotation.SaIgnore;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.example.constants.LanguageConstants;
import com.example.context.CommonParametersHolder;
import com.example.enums.DisEnableStatusEnum;
import com.example.mapper.AppUpgradeMapper;
import com.example.mapper.GuideVideoMapper;
import com.example.model.internal.entity.AppUpgradeDO;
import com.example.model.internal.entity.GuideVideoDO;
import com.example.model.internal.request.IssueAppUpgradeReq;
import com.example.model.internal.response.AppUpgradeResp;
import com.example.model.internal.response.GuideVideoResp;
import com.example.model.internal.response.UploadSpeedTestResp;
import com.example.service.AppVersionService;
import com.example.service.NetService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import top.continew.starter.core.validation.ValidationUtils;
import top.continew.starter.log.annotation.Log;
import top.continew.starter.web.model.R;

import java.io.IOException;
import java.util.List;

/**
 * 公共 API
 *
 * @author zexiao.huang
 * @since 2025/04/01
 */
@Tag(name = "公共 API")
@Log(module = "公共API")
@Slf4j
@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/common")
public class CommonController {

    private final AppVersionService appVersionService;
    private final AppUpgradeMapper appUpgradeMapper;

    @Log(ignore = true)
    @SaIgnore
    @Operation(summary = "获取设备的升级策略", description = "检查设备的app和前端是否需要升级，返回升级策略")
    @GetMapping("/app/upgrade")
    public AppUpgradeResp appUpgrade() {
        String deviceSn = CommonParametersHolder.getContext().getDeviceSn();
        String deviceMode = CommonParametersHolder.getContext().getDeviceMode();
        String appVersion = CommonParametersHolder.getContext().getAppVersion();
        return appVersionService.checkUpdate(deviceSn, deviceMode, appVersion);
    }


    @Log(ignore = true)
    @SaIgnore
    @Operation(summary = "指定设备下发升级策略", description = "指定设备下发APP和/或前端升级策略")
    @PostMapping("/app/upgrade/issue")
    public R issueAppUpgrade(@Validated @RequestBody IssueAppUpgradeReq req) {
        ValidationUtils.throwIf(
                req.getAppUpgradeId() == null || req.getFrontendUpgradeId() == null,
                "APP升级ID和前端升级ID至少需要提供一个"
        );

        // 下发APP升级策略
        AppUpgradeDO appUpgradeDO = appUpgradeMapper.selectById(req.getAppUpgradeId());
        ValidationUtils.throwIfNull(appUpgradeDO, "APP升级策略不存在");
        appVersionService.issueApp(appUpgradeDO, req.getDeviceSnList());
        return R.ok();
    }


    private final GuideVideoMapper guideVideoMapper;

    @Log(ignore = true)
    @SaIgnore
    @Operation(summary = "获取帮助中心的视频", description = "获取帮助中心的视频")
    @GetMapping("/app/guide")
    public List<GuideVideoResp> getGuideVideo() {
        String header_language = CommonParametersHolder.getContext().getLanguage();
        String language = StringUtils.isNotBlank(header_language)
                ? header_language : LanguageConstants.DEFAULT;
        Integer status = DisEnableStatusEnum.ENABLE.getValue();
        List<GuideVideoDO> guideVideoDOList = guideVideoMapper.selectList(
                // 语言 + 启用
                Wrappers.lambdaQuery(GuideVideoDO.class)
                        .eq(GuideVideoDO::getLanguage, language)
                        .eq(GuideVideoDO::getStatus, status)
                        .orderByAsc(GuideVideoDO::getId)
        );
        return guideVideoDOList.stream()
                .map(guideVideoDO -> GuideVideoResp.builder()
                        .videoTitle(guideVideoDO.getVideoTitle())
                        .videoUrl(guideVideoDO.getVideoUrl())
                        .thumbnailUrl(guideVideoDO.getThumbnailUrl())
                        .build())
                .toList();
    }


    private final NetService netService;

    @Log(ignore = true)
    @SaIgnore
    @Operation(summary = "测试下载速度", description = "测试下载速度")
    @GetMapping("/speedtest/download")
    public void download(@RequestParam(name = "sizeMB", defaultValue = "10") int sizeMB,
                         HttpServletResponse response
    ) throws IOException {
        netService.downloadSpeedTest(sizeMB, response);
    }

    @Log(ignore = true)
    @SaIgnore
    @Operation(summary = "测试上传速度", description = "测试上传速度，前端上传文件后返回上传速率信息")
    @PostMapping("/speedtest/upload")
    public UploadSpeedTestResp uploadSpeedTest(
            @Parameter(description = "测试文件，建议大小不超过1MB") @RequestParam("file") MultipartFile file,
            HttpServletRequest request
    ) {
        return netService.uploadSpeedTest(file, request);
    }

}
