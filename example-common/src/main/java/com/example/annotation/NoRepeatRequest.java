package com.example.annotation;


import java.lang.annotation.*;

/**
 * 防重复请求注解
 * @author zexiao.huang
 * @since 2025/5/31 15:02
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface NoRepeatRequest {
    Type limitType() default Type.TOKEN;

    int lockTime() default 3;

    /**
     * 自定义业务标识，用于区分不同业务场景
     * 示例值："order", "pay", "login"
     */
    String business() default "";

    enum Type {IP, TOKEN}

}