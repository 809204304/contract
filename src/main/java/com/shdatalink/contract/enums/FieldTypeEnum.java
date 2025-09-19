package com.shdatalink.contract.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 字段类型枚举
 */
@Getter
@AllArgsConstructor
public enum FieldTypeEnum {

    TEXT("文本"),
    NUMBER("数值"),
    BOOLEAN("布尔"),
    DATE("日期(yyyy-MM-dd)"),
    DATETIME("日期(yyyy-MM-dd HH:mm:ss)");

    private final String desc;
}
