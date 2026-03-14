/**
 * 基础设施层
 * @author zexiao.huang
 * @since 2026/3/14 16:24
 */
module mpd.infra {
    requires com.fasterxml.jackson.annotation;
    requires com.fasterxml.jackson.core;
    requires com.fasterxml.jackson.databind;
    requires continew.starter.core;
    requires continew.starter.data.mp;
    requires io.swagger.v3.oas.annotations;
    requires jakarta.annotation;
    requires jakarta.validation;
    requires static lombok;
    requires sa.token.core;
    requires spring.beans;
    requires spring.boot;
    requires spring.context;
    requires com.baomidou.mybatis.plus.core;
}