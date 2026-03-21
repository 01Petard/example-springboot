package com.example.service.impl;

import com.example.service.TestService;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.Map;

/**
 * @author zexiao.huang
 * @since 2026/3/21 19:52
 */
@Service
public class TestServiceImpl implements TestService {
    @Override
    public Map<String, Serializable> heart() {
        return Map.of(
                "你好", "再见"
        );
    }
}
