package com.example.mapper;

import com.example.model.internal.entity.UserDO;
import org.apache.ibatis.annotations.Mapper;
import top.continew.starter.data.mp.base.BaseMapper;

/**
 * 用户 Mapper
 *
 * @author zexiao.huang
 * @since 2026/3/21 21:36
 */
@Mapper
public interface UserMapper extends BaseMapper<UserDO> {
}
