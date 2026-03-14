package com.example.config.log;

import com.example.mapper.LogMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import top.continew.starter.log.annotation.ConditionalOnEnabledLog;
import top.continew.starter.log.dao.LogDao;
import top.continew.starter.trace.autoconfigure.TraceProperties;

/**
 * 日志配置
 *
 * @author zhaoweikang
 * @since 2024/05/07 16:31
 */
@Configuration
@ConditionalOnEnabledLog
public class LogConfig {

    /**
     * 日志持久层接口本地实现类
     */
    @Bean
    public LogDao logDao(LogMapper logMapper, TraceProperties traceProperties) {
        return new LogDaoLocalImpl(logMapper, traceProperties);
    }
}
