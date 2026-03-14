/**
 * 领域层
 * 只放 数据模型。
 *
 * @author zexiao.huang
 * @since 2026/3/14 16:26
 */
module mpd.domain {
    requires com.baomidou.mybatis.plus.annotation;
    requires com.fasterxml.jackson.annotation;
    requires continew.starter.extension.crud.mp;
    requires continew.starter.security.crypto;
    requires io.swagger.v3.oas.annotations;
    requires jakarta.validation;
    requires static lombok;
}