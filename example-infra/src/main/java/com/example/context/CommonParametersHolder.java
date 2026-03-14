package com.example.context;

/**
 * 公共参数上下文 Holder
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/05
 */
public class CommonParametersHolder {
    private static final ThreadLocal<CommonParametersContext> CONTEXT_HOLDER = new ThreadLocal<>();

    private CommonParametersHolder() {
    }

    /**
     * 设置上下文
     *
     * @param context 上下文
     */
    public static void setContext(CommonParametersContext context) {
        CONTEXT_HOLDER.set(context);
    }

    /**
     * 获取上下文
     *
     * @return 上下文
     */
    public static CommonParametersContext getContext() {
        return CONTEXT_HOLDER.get();
    }

    /**
     * 清除上下文
     */
    public static void clearContext() {
        CONTEXT_HOLDER.remove();
    }
}
