package com.shdatalink.contract.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shdatalink.contract.controller.resp.ContractPageVO;
import com.shdatalink.contract.entity.Contract;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ContractMapper extends BaseMapper<Contract> {


    /**
     * 分页查询报警记录信息
     *
     * @param qw 查询条件包装器，用于构造查询条件
     */
    Page<ContractPageVO> pageQuery(Page<Contract> page, @Param(Constants.WRAPPER) QueryWrapper<Contract> qw);
}
