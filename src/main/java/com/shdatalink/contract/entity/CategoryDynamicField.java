package com.shdatalink.contract.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.shdatalink.contract.enums.BizModuleEnum;
import com.shdatalink.contract.enums.FieldTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("t_category_dynamic_field")
public class CategoryDynamicField {

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 品类ID
     */
    private Long categoryId;

    /**
     * 业务模块，例如：CONTRACT,PAYMENT等
     */
    private BizModuleEnum bizModule;

    /**
     * 字段编码
     */
    private String fieldCode;

    /**
     * 字段名称
     */
    private String fieldName;

    /**
     * 字段类型：text,number,date,select等
     */
    private FieldTypeEnum fieldType;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 是否必填：0-否，1-是
     */
    private Boolean required;

    /**
     * 默认值
     */
    private String defaultValue;

    /**
     * 最小值，适用于数字类型
     */
    private BigDecimal minValue;

    /**
     * 最大值，适用于数字类型
     */
    private BigDecimal maxValue;

    /**
     * 最小长度，适用于文本类型
     */
    private Long minLength;

    /**
     * 最大长度，适用于文本类型
     */
    private Long maxLength;

    /**
     * 校验规则，如正则表达式或特定验证标识
     */
    private String validRule;

    /**
     * 校验失败提示信息
     */
    private String validMessage;

    /**
     * 状态：0-禁用，1-启用
     */
    private Boolean status;

    private LocalDateTime createTime;
    private LocalDateTime updateTime;


}
