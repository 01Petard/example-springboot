/**
 * 通用层
 * 原则：不能依赖任何业务模块，所有模块都可以依赖它
 *
 * @author zexiao.huang
 * @since 2026/3/14 16:27
 */
module mpd.common {
    requires cn.hutool.core;
    requires continew.starter.cache.redisson;
    requires continew.starter.core;
    requires static lombok;
    requires org.apache.commons.lang3;
    requires sa.token.core;
    requires spring.beans;
    requires spring.context;
}