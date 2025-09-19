package com.shdatalink.contract.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 业务模块枚举
 */
@Getter
@AllArgsConstructor
public enum BizModuleEnum {

    CONTRACT("合同"),
    PAYMENT("付款"),
    ;
    private final String desc;
}
