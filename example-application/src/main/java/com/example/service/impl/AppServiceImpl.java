package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.mapper.AppMapper;
import com.example.model.internal.entity.AppDO;
import com.example.service.AppService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import top.continew.starter.data.mp.service.impl.ServiceImpl;

/**
 * 应用业务实现
 *
 * @author chengzi
 * @author Charles7c
 * @since 2024/10/17 16:03
 */
@Service
@RequiredArgsConstructor
public class AppServiceImpl extends ServiceImpl<AppMapper, AppDO> implements AppService {

    @Override
    public AppDO getByAccessKey(String accessKey) {
        return this.getOne(
                new LambdaQueryWrapper<AppDO>()
                        .eq(AppDO::getAccessKey, accessKey)
        );
    }
}