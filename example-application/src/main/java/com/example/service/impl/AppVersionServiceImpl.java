package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.constants.CacheConstants;
import com.example.mapper.AppUpgradeMapper;
import com.example.model.internal.dto.AppVersionDto;
import com.example.model.internal.entity.AppUpgradeDO;
import com.example.model.internal.response.AppUpgradeResp;
import com.example.service.AppVersionService;
import com.example.utils.VersionUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import top.continew.starter.cache.redisson.util.RedisUtils;

import java.time.Duration;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

/**
 * 应用版本服务
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/12
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class AppVersionServiceImpl implements AppVersionService {

    private final AppUpgradeMapper appUpgradeMapper;

    @Override
    public AppUpgradeResp checkUpdate(String deviceSn, String deviceMode, String appVersion, String frontendVersion) {
        // 检查APP版本升级
        AppUpgradeDO appUpgradeDO = checkAppUpgrade(deviceSn, deviceMode, appVersion);

        // 如果APP不需要升级，返回null
        if (appUpgradeDO == null) {
            return null;
        }

        // 构建升级响应
        return createAppUpdateResponse(appUpgradeDO);
    }

    /**
     * 检查APP版本升级
     *
     * @param deviceSn   设备序列号
     * @param deviceMode 设备型号
     * @param appVersion 当前APP版本
     * @return 需要升级的APP版本信息，如果不需要升级则返回null
     */
    private AppUpgradeDO checkAppUpgrade(String deviceSn, String deviceMode, String appVersion) {
        VersionUtils currentVersion = VersionUtils.parse(appVersion);
        AppUpgradeDO appUpgradeDO = getRecommendedStableVersion(deviceMode);
        AppUpgradeDO customAppUpgradeDO = getCustomUpgradeVersion(deviceSn, currentVersion);

        if (Objects.nonNull(customAppUpgradeDO) && Objects.nonNull(appUpgradeDO)
                && VersionUtils.parse(customAppUpgradeDO.getVersion()).compare(VersionUtils.parse(appUpgradeDO.getVersion())) >= 1) {
            appUpgradeDO = customAppUpgradeDO;
        }

        // 没有找到合适的升级版本
        if (appUpgradeDO == null) {
            return null;
        }

        // 目标版本号，格式：major.minor.patch
        VersionUtils targetVersion = VersionUtils.parse(appUpgradeDO.getVersion());

        // 目标版本大于当前版本时，返回升级信息
        if (targetVersion.compare(currentVersion) >= 1) {
            return appUpgradeDO;
        }

        // 目标版本小于或等于当前版本，无需升级
        return null;
    }


    @Override
    public void issueApp(AppUpgradeDO appUpgradeDO, List<String> deviceSnList) {
        for (String deviceSn : deviceSnList) {
            RedisUtils.set(
                    CacheConstants.MPD_DEVICE_CUSTOM_APP_UPGRADE_KEY_PREFIX + deviceSn,
                    appUpgradeDO.getId(),
                    Duration.ofDays(14)
            );
        }
    }

    /**
     * 获取推荐稳定版版本 是否已到上线时间
     * 筛选条件：isLastStable=1且id最大的
     *
     * @param deviceMode 设备型号
     * @return 推荐推荐稳定版本 如果不存在则返回null
     */
    @Override
    public AppUpgradeDO getRecommendedStableVersion(String deviceMode) {
        return appUpgradeMapper.selectOne(new LambdaQueryWrapper<AppUpgradeDO>()
                .eq(AppUpgradeDO::getIsLastStable, true)
                .isNull(AppUpgradeDO::getDeletedAt)
                .eq(AppUpgradeDO::getDeviceMode, deviceMode)
                .le(AppUpgradeDO::getPublishDate, LocalDate.now())
                .orderByDesc(AppUpgradeDO::getId)
                .last("limit 1")
        );
    }

    /**
     * 获取指定设备的自动升级版本
     *
     * @param deviceSn       设备序列号
     * @param currentVersion 当前版本
     * @return 自定义升级版本 如果不存在则返回null
     */
    private AppUpgradeDO getCustomUpgradeVersion(String deviceSn, VersionUtils currentVersion) {
        String cacheKey = CacheConstants.MPD_DEVICE_CUSTOM_APP_UPGRADE_KEY_PREFIX + deviceSn;
        Long customAppUpgradeId = RedisUtils.get(cacheKey);
        if (customAppUpgradeId == null) {
            return null;
        }

        AppUpgradeDO appUpgradeDO = appUpgradeMapper.selectById(customAppUpgradeId);
        if (Objects.isNull(appUpgradeDO) || Objects.nonNull(appUpgradeDO.getDeletedAt())) {
            RedisUtils.delete(cacheKey);
            return null;
        }

        if (VersionUtils.parse(appUpgradeDO.getVersion()).compare(currentVersion) <= 0) {
            RedisUtils.delete(cacheKey);
            return null;
        }

        return LocalDate.now().isBefore(appUpgradeDO.getPublishDate()) ? null : appUpgradeDO;
    }

    /**
     * 创建App更新响应
     *
     * @param appUpgradeDO      App版本升级信息（可为null）
     * @return 更新响应
     */
    private AppUpgradeResp createAppUpdateResponse(AppUpgradeDO appUpgradeDO) {
        AppVersionDto appVersionDto = null;
        boolean forceUpdate = false;

        // 设置APP版本信息
        if (appUpgradeDO != null) {
            appVersionDto = new AppVersionDto();
            appVersionDto.setVersion(appUpgradeDO.getVersion());
            appVersionDto.setNumericVersion(appUpgradeDO.getNumericVersion());
            appVersionDto.setAppSize(appUpgradeDO.getAppSize());
            appVersionDto.setIntroduce(appUpgradeDO.getIntroduce());
            appVersionDto.setUrl(appUpgradeDO.getAppUrl());
            appVersionDto.setDigitalSignature(appUpgradeDO.getDigitalSignature());
            appVersionDto.setIsStable(appUpgradeDO.getIsLastStable());
            appVersionDto.setIsForce(appUpgradeDO.getIsForce());
            // 如果APP需要强制升级，则设置forceUpdate为true
            if (Boolean.TRUE.equals(appUpgradeDO.getIsForce())) {
                forceUpdate = true;
            }
        }

        return AppUpgradeResp.builder()
                .appVersion(appVersionDto)
                .forceUpdate(forceUpdate)
                .build();
    }
}
