package com.example.service;

import com.example.model.internal.entity.AppUpgradeDO;
import com.example.model.internal.response.AppUpgradeResp;

import java.util.List;

/**
 * 应用版本服务接口
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/12
 */
public interface AppVersionService {

    /**
     * app检查升级
     *
     * @param deviceSn 设备sn
     * @param deviceMode 设备型号
     * @param appVersion app当前版本号
     * @param frontendVersion 前端当前版本号
     * @return 升级策略结果
     */
    AppUpgradeResp checkUpdate(String deviceSn, String deviceMode, String appVersion, String frontendVersion);

    /**
     * 下发自定义升级指令
     *
     * @param appUpgradeDO 升级策略
     * @param deviceSnList 设备sn列表
     */
    void issueApp(AppUpgradeDO appUpgradeDO, List<String> deviceSnList);

    /**
     * 获取推荐稳定版版本
     *
     * @param deviceMode 设备型号
     * @return 推荐稳定版本 如果不存在则返回null
     */
    AppUpgradeDO getRecommendedStableVersion(String deviceMode);
}
