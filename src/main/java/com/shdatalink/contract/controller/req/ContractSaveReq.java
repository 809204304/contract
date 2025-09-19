package com.shdatalink.contract.controller.req;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

@Data
public class ContractSaveReq {

    private Long id;

    /**
     * 合同编号
     */
    private String contractNo;

    /**
     * 合同类型：ONLINE-在线合同，OFFLINE-线下补录
     */
    private String contractType;

    /**
     * 品类(例如动力煤，焦炭等)
     */
    @NotNull
    private Long categoryId;

    /**
     * 买方企业统一社会编码
     */
    private String buyerUscc;

    /**
     * 买方企业名称
     */
    private String buyerName;

    /**
     * 卖方企业统一社会编码
     */
    private String sellerUscc;

    /**
     * 卖方企业名称
     */
    private String sellerName;

    /**
     * 签订日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate signDate;

    /**
     * 基准价格
     */
    private BigDecimal unitPrice;

    /**
     * 数量
     */
    private BigDecimal quantity;

    /**
     * 执行开始日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @JsonSerialize(using = LocalDateSerializer.class)
    private LocalDate startDate;

    /**
     * 执行截止日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @JsonSerialize(using = LocalDateSerializer.class)
    private LocalDate endDate;

    /**
     * 合同动态字段(json格式)
     */
    private Map<String, Object> dynamicFields;

}
