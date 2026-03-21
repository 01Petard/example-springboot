package com.example.service;

import java.util.concurrent.TimeUnit;

/**
 * 延时任务 服务接口
 *
 * @author zexiao.huang
 * @since 2025/04/14
 */
public interface DelayedTaskService {

    void scheduleTask(String taskId, Runnable task, long delay, TimeUnit unit);

    boolean cancelTask(String taskId);

    void shutdown();
}
