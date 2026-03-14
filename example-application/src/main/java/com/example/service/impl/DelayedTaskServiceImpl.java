package com.example.service.impl;

import com.example.service.DelayedTaskService;
import jakarta.annotation.PreDestroy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.concurrent.*;

/**
 * 延迟任务服务
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/14
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class DelayedTaskServiceImpl implements DelayedTaskService {

    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
    private final ConcurrentHashMap<String, ScheduledFuture<?>> tasks = new ConcurrentHashMap<>();

    @Override
    public void scheduleTask(String taskId, Runnable task, long delay, TimeUnit unit) {
        ScheduledFuture<?> scheduledTask = scheduler.schedule(task, delay, unit);
        tasks.put(taskId, scheduledTask);
    }

    @Override
    public boolean cancelTask(String taskId) {
        ScheduledFuture<?> scheduledTask = tasks.remove(taskId);
        if (scheduledTask != null) {
            return scheduledTask.cancel(false);
        }
        return false;
    }

    @Override
    @PreDestroy
    public void shutdown() {
        scheduler.shutdown();
        try {
            if (!scheduler.awaitTermination(60, TimeUnit.SECONDS)) {
                scheduler.shutdownNow();
                if (!scheduler.awaitTermination(60, TimeUnit.SECONDS)) {
                    log.error("Scheduler did not terminate");
                }
            }
        } catch (InterruptedException ie) {
            scheduler.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
