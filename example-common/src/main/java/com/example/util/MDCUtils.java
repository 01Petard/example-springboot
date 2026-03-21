package com.example.util;

import org.slf4j.MDC;

import java.util.Map;

/**
 * MDCUtils
 * @author zexiao.huang
 * @since 2025-06-30 09:28:54
 */
public class MDCUtils {
    public static void runWithContext(Runnable task) {
        Map<String, String> contextMap = MDC.getCopyOfContextMap();
        Runnable wrapped = () -> {
            if (contextMap != null) {
                MDC.setContextMap(contextMap);
            }
            try {
                task.run();
            } finally {
                MDC.clear();
            }
        };
        wrapped.run();
    }
}

