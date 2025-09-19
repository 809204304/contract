package com.shdatalink.contract.controller.req;

import com.shdatalink.contract.dto.DynamicQueryParam;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class ContractPageQuery {

    /**
     * 页码
     */
    private Integer pageNo = 1;
    /**
     * 每页显示条数
     */
    private Integer pageSize = 10;

    /**
     * 品类
     */
    @NotNull(message = "品类ID不能为空")
    private Long categoryId;

    /**
     * 检索参数
     */
    private List<DynamicQueryParam> params;

}
