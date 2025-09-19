package com.shdatalink.contract.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 检索类型枚举
 */
@Getter
@AllArgsConstructor
public enum SearchTypeEnum {

    like("模糊查询"),
    gt("大于"),
    lt("小于"),
    ge("大于等于"),
    le("小于等于"),
    in("小于等于"),
    between("区间"),
    eq("相等");

    private final String desc;
}
