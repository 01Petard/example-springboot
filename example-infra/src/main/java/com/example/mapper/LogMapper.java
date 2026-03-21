package com.example.mapper;

import com.example.model.internal.entity.LogDO;
import org.apache.ibatis.annotations.Mapper;
import top.continew.starter.data.mp.base.BaseMapper;

/**
 * 系统日志 Mapper
 *
 * @author Charles7c
 * @since 2022/12/22 21:47
 */
@Mapper
public interface LogMapper extends BaseMapper<LogDO> {
}
