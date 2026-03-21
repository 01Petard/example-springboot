package com.example.aspect;

import com.example.annotation.NoRepeatRequest;
import com.example.util.HttpUtils;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import top.continew.starter.core.exception.BadRequestException;

import java.lang.reflect.Method;
import java.util.concurrent.TimeUnit;

/**
 * 防重复请求切面
 * @author zexiao.huang
 * @since 2025/5/31 15:06
 */
@Aspect
@Component
public class NoRepeatRequestAspect {

    private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);

    private final StringRedisTemplate redisTemplate;

    public NoRepeatRequestAspect(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Around("@annotation(com.example.annotation.NoRepeatRequest)")
    public Object around(ProceedingJoinPoint pjp) throws Throwable {
        MethodSignature signature = (MethodSignature) pjp.getSignature();
        Method method = signature.getMethod();
        NoRepeatRequest annotation = method.getAnnotation(NoRepeatRequest.class);

        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes()).getRequest();

        // 获取注解中的 business 字段
        String businessFromAnno = annotation.business();

        // 获取方法参数中的 business 值（如果存在）
        String businessValue = getBusinessFromArgs(pjp, businessFromAnno);

        // 获取唯一标识（IP 或 Token）
        String uniqueKeyPart = generateUniqueKey(annotation, request);

        // 构建最终 key
        String lockKey = "REPEAT_REQUEST_LOCK:" + businessValue + ":" + uniqueKeyPart;

        // 加锁时间
        int lockTime = annotation.lockTime();

        // 尝试加锁
        Boolean isLocked = redisTemplate.opsForValue().setIfAbsent(lockKey, "1", lockTime, TimeUnit.SECONDS);
        log.info("[] --- 防重复请求: {}, 锁名={}", isLocked, lockKey);

        if (Boolean.TRUE.equals(isLocked)) {
            // 执行业务逻辑
            return pjp.proceed();
        } else {
            log.warn("重复请求，已被拦截，锁名={}", lockKey);
            throw new BadRequestException("请勿重复操作");
        }
    }

    /**
     * 如果注解有设置 business，则尝试从方法参数中获取对应的值
     */
    private String getBusinessFromArgs(ProceedingJoinPoint pjp, String annoBusiness) {
        if (annoBusiness == null || annoBusiness.isEmpty()) {
            return "";
        }

        Object[] args = pjp.getArgs();
        String[] paramNames = ((MethodSignature) pjp.getSignature()).getParameterNames();

        for (int i = 0; i < paramNames.length; i++) {
            if (paramNames[i].equals(annoBusiness) && args[i] instanceof String) {
                return (String) args[i];
            }
        }

        // 如果没有找到匹配参数，返回默认值或抛出异常
        // 默认 fallback 到静态值
        return annoBusiness;
    }

    /**
     * 根据 limitType 生成唯一标识
     */
    private String generateUniqueKey(NoRepeatRequest annotation, HttpServletRequest request) {
        switch (annotation.limitType()) {
            case TOKEN:
                // 从 header 中获取 token，默认取 "Authorization" 字段
                String token = request.getHeader("Authorization");
                if (token == null || token.trim().isEmpty()) {
                    throw new BadRequestException("缺少 token，请登录后再试");
                }
                return token;
            case IP:
                // 获取直连IP（可能因为代理误杀）
                return HttpUtils.getRealIp(request);
            default:
                throw new UnsupportedOperationException("不支持的 limitType 类型");
        }
    }
}
