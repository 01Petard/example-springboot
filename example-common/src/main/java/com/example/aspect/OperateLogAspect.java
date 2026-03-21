//package com.example.aspect;
//
//import com.alibaba.fastjson.JSON;
//import com.example.annotation.OperateLog;
//import com.example.util.HttpUtils;
//import com.example.util.IpRegionUtils;
//import com.example.util.MDCUtils;
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import jakarta.annotation.Resource;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import lombok.extern.slf4j.Slf4j;
//import org.aspectj.lang.JoinPoint;
//import org.aspectj.lang.Signature;
//import org.aspectj.lang.annotation.AfterReturning;
//import org.aspectj.lang.annotation.AfterThrowing;
//import org.aspectj.lang.annotation.Aspect;
//import org.aspectj.lang.annotation.Pointcut;
//import org.aspectj.lang.reflect.MethodSignature;
//import org.slf4j.MDC;
//import org.springframework.beans.factory.annotation.Qualifier;
//import org.springframework.boot.context.properties.bind.BindResult;
//import org.springframework.core.annotation.AnnotationUtils;
//import org.springframework.stereotype.Component;
//import org.springframework.web.context.request.RequestContextHolder;
//import org.springframework.web.context.request.ServletRequestAttributes;
//import org.springframework.web.multipart.MultipartFile;
//import org.springframework.web.servlet.ModelAndView;
//
//import java.io.PrintWriter;
//import java.io.StringWriter;
//import java.lang.reflect.Method;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Objects;
//import java.util.concurrent.Executor;
//
//
///**
// * 操作日志记录处理,对所有OperateLog注解的Controller进行操作日志监控
// * @author zexiao.huang
// * @since 2025-06-23 11:51
// */
//@Slf4j
//@Aspect
//@Component
//public class OperateLogAspect {
//
//    private static final String POINT_CUT =
//            "@within(com.sunny.mould.mes.common.annotation.OperateLog) ||" +
//                    "@annotation(com.sunny.mould.mes.common.annotation.OperateLog)";
//
//    @Qualifier("apiExecutor")
//    private final Executor executor;
//
//    public OperateLogAspect(@Qualifier("apiExecutor") Executor executor) {
//        this.executor = executor;
//    }
//
//    @Resource
//    private OperateLogMapper operateLogMapper;
//
//    @Pointcut(POINT_CUT)
//    public void logPointCut() {
//    }
//    @AfterReturning(pointcut = "logPointCut()")
//    public void doAfterReturning(JoinPoint joinPoint) {
//        handleLog(joinPoint, null);
//    }
//
//    @AfterThrowing(value = "logPointCut()", throwing = "e")
//    public void doAfterThrowing(JoinPoint joinPoint, Exception e) {
//        handleLog(joinPoint, e);
//    }
//
//    protected void handleLog(final JoinPoint joinPoint, final Exception e) {
//        try {
//            OperateLog operateLog = this.getAnnotationLog(joinPoint);
//            if (operateLog == null) {
//                return;
//            }
//            this.submitLog(joinPoint, e);
//        } catch (Exception exp) {
//            log.error("保存操作日志异常:{}", exp.getMessage());
//        }
//    }
//
//    private OperateLog getAnnotationLog(JoinPoint joinPoint) throws Exception {
//        Signature signature = joinPoint.getSignature();
//        MethodSignature methodSignature = (MethodSignature) signature;
//        Method method = methodSignature.getMethod();
//        OperateLog classAnnotation = AnnotationUtils.findAnnotation(method.getDeclaringClass(), OperateLog.class);
//        if (classAnnotation != null) {
//            return classAnnotation;
//        }
//        return AnnotationUtils.findAnnotation(method, OperateLog.class);
//    }
//
//    /**
//     * 获取swagger ApiTag
//     * @param joinPoint
//     * @return
//     */
//    private Tag getApi(JoinPoint joinPoint) {
//        Signature signature = joinPoint.getSignature();
//        MethodSignature methodSignature = (MethodSignature) signature;
//        Method method = methodSignature.getMethod();
//        return AnnotationUtils.findAnnotation(method.getDeclaringClass(), Tag.class);
//    }
//
//    /**
//     * 获取swagger ApiOperation
//     * @param joinPoint
//     * @return
//     */
//    private Operation getApiOperation(JoinPoint joinPoint) {
//        Signature signature = joinPoint.getSignature();
//        MethodSignature methodSignature = (MethodSignature) signature;
//        Method method = methodSignature.getMethod();
//
//        if (method != null) {
//            return method.getAnnotation(Operation.class);
//        }
//        return null;
//    }
//
//    /**
//     * 提交存储操作日志
//     * @param joinPoint
//     * @param e
//     */
//    private void submitLog(final JoinPoint joinPoint, final Throwable e) {
//        HttpServletRequest request = ((ServletRequestAttributes) Objects.requireNonNull(RequestContextHolder.getRequestAttributes())).getRequest();
//
//        // 主线程中提取：RequestContext、登录上下文
//        User user = SecurityHelper.getCurrentUser().getUser();
//        if (user == null) {
//            log.debug("不需要记录无认证的操作记录");
//            return;
//        }
//
//        Long orgId = SecurityHelper.getOrgId();
//        String url = request.getRequestURI();
//        String ip = HttpUtils.getRealIp(request);
//        String ipRegion = IpRegionUtils.getRegion(ip);
//        String userAgent = HttpUtils.getUserAgent();
//        String className = joinPoint.getTarget().getClass().getName();
//        String methodName = joinPoint.getSignature().getName();
//        String operateMethod = className + "." + methodName;
//        Object[] args = joinPoint.getArgs();
//
//        // 构建操作日志对象
//        OperateLogEntity operateLog = OperateLogEntity.builder()
//                .orgId(orgId)
//                .operateUserId(user.getId())
//                .operateUserName(user.getNickname())
//                .url(url)
//                .method(operateMethod)
//                .param(buildParamString(args))
//                .ip(ip)
//                .ipRegion(ipRegion)
//                .userAgent(userAgent)
//                .traceId(Objects.toString(MDC.get("sunny-baer"), "traceId is missing"))
//                .build();
//        // 填充成功/失败参数
//        String failReason = null;
//        boolean successFlag = true;
//        if (e != null) {
//            successFlag = false;
//            failReason = getExceptionString(e);
//        }
//        operateLog.setSuccessFlag(successFlag);
//        operateLog.setFailReason(failReason);
//        // 填充接口类的描述
//        Operation apiOperation = this.getApiOperation(joinPoint);
//        if (apiOperation != null) {
//            operateLog.setContent(apiOperation.summary());
//        }
//        // 填充接口方法的描述
//        Tag api = this.getApi(joinPoint);
//        if (api != null) {
//            operateLog.setModule(api.name());
//        }
//        // 保存操作日志
//        executor.execute(() -> MDCUtils.runWithContext(() -> {
//            try {
//                operateLogMapper.insert(operateLog);
//            } catch (Exception ee) {
//                log.error("操作日志保存失败: {}", ee.getMessage());
//            } finally {
//                MDC.clear(); // 在子线程内清理自己的 traceId
//            }
//        }));
//
//    }
//
//
//    private String buildParamString(Object[] args) {
//        if (args == null || args.length == 0) {
//            return "";
//        }
//
//        List<Object> filterArgs = new ArrayList<>();
//        for (Object arg : args) {
//            if (arg == null) {
//                continue;
//            }
//            if (arg instanceof HttpServletRequest
//                    || arg instanceof HttpServletResponse
//                    || arg instanceof ModelAndView
//                    || arg instanceof MultipartFile
//                    || arg instanceof BindResult) {
//                continue;
//            }
//            filterArgs.add(arg);
//        }
//        return JSON.toJSONString(filterArgs);
//    }
//
//
//    /**
//     * 获取异常字符串，并限制最大长度为 maxLength
//     */
//    private String getExceptionString(Throwable e) {
//        StringWriter sw = new StringWriter();
//        try (PrintWriter pw = new PrintWriter(sw)) {
//            e.printStackTrace(pw);
//        }
//
//        String stackTrace = sw.toString();
//
//        int maxLength = 512;
//        // 截断 + 添加省略号
//        if (stackTrace.length() > maxLength) {
//            return stackTrace.substring(0, maxLength) + "...";
//        }
//
//        return stackTrace;
//    }
//
//}
