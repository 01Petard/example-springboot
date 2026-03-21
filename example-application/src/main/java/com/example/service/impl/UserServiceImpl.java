package com.example.service.impl;

import com.example.mapper.UserMapper;
import com.example.model.internal.entity.UserDO;
import com.example.service.UserService;
import org.springframework.stereotype.Service;
import top.continew.starter.data.mp.service.impl.ServiceImpl;

/**
 * 用户服务实现类
 *
 * @author zexiao.huang
 * @since 2026/3/21 21:35
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, UserDO> implements UserService {
}
