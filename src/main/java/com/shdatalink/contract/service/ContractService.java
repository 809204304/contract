package com.shdatalink.contract.service;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shdatalink.contract.controller.req.ContractPageQuery;
import com.shdatalink.contract.controller.req.ContractSaveReq;
import com.shdatalink.contract.controller.resp.ContractDetail;
import com.shdatalink.contract.controller.resp.ContractPageVO;
import com.shdatalink.contract.entity.Contract;
import com.shdatalink.contract.entity.ContractExtend;
import com.shdatalink.contract.enums.BizModuleEnum;
import com.shdatalink.contract.mapper.ContractExtendMapper;
import com.shdatalink.contract.mapper.ContractMapper;
import com.shdatalink.contract.service.handler.DynamicFieldHandler;
import com.shdatalink.contract.service.handler.DynamicFieldValidator;
import com.shdatalink.contract.utils.CamelToUnderlineConvertUtil;
import com.shdatalink.contract.utils.DynamicQueryUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ContractService {

    private final ContractMapper contractMapper;
    private final ContractExtendMapper contractExtendMapper;
    private final CategoryService categoryService;

    private final static BizModuleEnum BIZ_MODULE = BizModuleEnum.CONTRACT;


    @Transactional(rollbackFor = Exception.class)
    public boolean save(ContractSaveReq req) {
        Contract contract = BeanUtil.copyProperties(req, Contract.class);
        // 1. 验证动态字段
        DynamicFieldValidator.validate(BIZ_MODULE, req.getCategoryId(), req.getDynamicFields());

        // 3、序列化动态字段
        ContractExtend contractExtend = this.getContractExtendOrNew(req.getId());
        contractExtend.setDynamicFields(DynamicFieldHandler.serialize(BIZ_MODULE, req.getCategoryId(), req.getDynamicFields()));

        // 4. 保存合同
        contract.setSecondCategoryId(req.getCategoryId());
        contract.setFirstCategoryId(categoryService.getParentCategory(req.getCategoryId()).getId());
        contract.setStatus("执行中");

        contractMapper.insertOrUpdate(contract);
        contractExtend.setId(contract.getId());
        contractExtendMapper.insertOrUpdate(contractExtend);
        return true;
    }

    public Page<ContractPageVO> pageQuery(ContractPageQuery req) {
        // 1. 生成分页查询参数对象
        QueryWrapper<Contract> queryWrapper = new QueryWrapper<Contract>()
                .eq("m.first_category_id", req.getCategoryId());
        DynamicQueryUtils.buildQueryWrapper(req.getParams(), queryWrapper);
        queryWrapper.orderByDesc("m.create_time");

        // 2. 执行分页查询
        return contractMapper.pageQuery(new Page<>(req.getPageNo(), req.getPageSize()), queryWrapper);
    }

    public ContractDetail detail(Long id) {
        // 1. 查询合同基本信息
        Contract contract = Optional.ofNullable(contractMapper.selectById(id)).orElseThrow(() -> new RuntimeException("合同不存在"));
        ContractDetail vo = BeanUtil.copyProperties(contract, ContractDetail.class);

        // 2. 查询合同扩展信息,反序列化动态字段
        ContractExtend contractExtend = Optional.ofNullable(contractExtendMapper.selectById(id)).orElseThrow(() -> new RuntimeException("合同扩展不存在"));
        vo.setDynamicFields(DynamicFieldHandler.deserialize(BIZ_MODULE, contract.getSecondCategoryId(), contractExtend.getDynamicFields()));
        return vo;
    }

    private ContractExtend getContractExtendOrNew(Long id) {
        return Optional.ofNullable(contractExtendMapper.selectById(id)).orElse(new ContractExtend());
    }
}
