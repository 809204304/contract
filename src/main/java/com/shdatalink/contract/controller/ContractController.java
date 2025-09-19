package com.shdatalink.contract.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shdatalink.contract.controller.req.ContractPageQuery;
import com.shdatalink.contract.controller.req.ContractSaveReq;
import com.shdatalink.contract.controller.resp.ContractDetail;
import com.shdatalink.contract.controller.resp.ContractPageVO;
import com.shdatalink.contract.service.ContractService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 合同管理
 */
@RestController
@RequestMapping(value = "contract")
@RequiredArgsConstructor
public class ContractController {

    private final ContractService contractService;

    @PostMapping("save")
    public boolean save(@RequestBody @Validated ContractSaveReq req) {
        return contractService.save(req);
    }

    @PostMapping("page")
    public Page<ContractPageVO> pageQuery(@RequestBody @Validated ContractPageQuery req) {
        return contractService.pageQuery(req);
    }

    @GetMapping("detail")
    public ContractDetail detail(@RequestParam Long id) {
        return contractService.detail(id);
    }

}
