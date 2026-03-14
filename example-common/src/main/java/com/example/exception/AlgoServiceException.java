package com.example.exception;

import top.continew.starter.core.exception.BusinessException;

import java.io.Serial;

/**
 * 算法服务调用异常
 * 数据不完整导致的错误，返回的httpStatus是200，code是422
 *
 * @author zexiao.huang
 * @since 2025/12/30
 */
public class AlgoServiceException extends BusinessException {

    @Serial
    private static final long serialVersionUID = 1L;

    public AlgoServiceException(String message) {
        super(message);
    }

    public AlgoServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}

