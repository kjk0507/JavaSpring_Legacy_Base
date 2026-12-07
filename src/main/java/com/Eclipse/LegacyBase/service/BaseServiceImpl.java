package com.Eclipse.LegacyBase.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Eclipse.LegacyBase.domain.BaseDTO;
import com.Eclipse.LegacyBase.mapper.BaseMapper;

@Service
public class BaseServiceImpl implements BaseService {

    @Autowired
    private BaseMapper baseMapper;

    @Override
    public BaseDTO getUserInfo(BaseDTO dto) {   	
        return baseMapper.getUserInfo(dto);
    }
}
