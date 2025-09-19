package com.shdatalink.contract.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.shdatalink.contract.dto.DynamicField;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName(value = "t_contract_extend", autoResultMap = true)
public class ContractExtend {

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 合同动态字段(json格式)
     */
//    @TableField(typeHandler = JacksonTypeHandler.class)
    private String dynamicFields;

    private LocalDateTime createTime;
    private LocalDateTime updateTime;


}
