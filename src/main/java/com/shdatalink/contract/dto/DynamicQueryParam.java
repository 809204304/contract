package com.shdatalink.contract.dto;

import com.shdatalink.contract.enums.SearchTypeEnum;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 动态查询参数
 */
@Data
public class DynamicQueryParam {

    /**
     * 检索字段名
     */
    @NotBlank(message = "检索字段名不能为空")
    private String field;

    /**
     * 检索值
     */
    private Object value;

    /**
     * 检索类型.不传默认执行“等于”查询
     */
    private SearchTypeEnum searchType;

}
