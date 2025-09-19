package com.shdatalink.contract.controller.resp;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.core.type.TypeReference;
import com.shdatalink.contract.enums.BizModuleEnum;
import com.shdatalink.contract.service.handler.DynamicFieldHandler;
import com.shdatalink.contract.utils.JsonUtils;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Data
public class ContractPageVO {

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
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
     * 一级品类(煤炭，钢材、农产品的等)
     */
    private Long firstCategoryId;

    /**
     * 二级品类(例如动力煤，焦炭等)
     */
    private Long secondCategoryId;

    /**
     * 合同状态
     */
    private String status;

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
    private LocalDate startDate;

    /**
     * 执行截止日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    /**
     * 合同动态字段(json格式)
     */
    private Map<String, Object> dynamicFields;

    @JsonIgnore
    private String dynamicFieldsJson;

    public Map<String, Object> getDynamicFields() {
        if (StringUtils.isBlank(dynamicFieldsJson)) {
            return new HashMap<>();
        }
        return DynamicFieldHandler.deserialize(BizModuleEnum.CONTRACT, secondCategoryId, dynamicFieldsJson);
    }
}
