package com.example.mapper;

import com.example.model.internal.entity.AppDO;
import org.apache.ibatis.annotations.Mapper;
import top.continew.starter.data.mp.base.BaseMapper;

/**
 * 应用 Mapper
 *
 * @author chengzi
 * @since 2024/10/17 16:03
 */
@Mapper
public interface AppMapper extends BaseMapper<AppDO> {
}