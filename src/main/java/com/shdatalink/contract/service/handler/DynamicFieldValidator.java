package com.shdatalink.contract.service.handler;

import com.shdatalink.contract.config.exception.BizException;
import com.shdatalink.contract.config.exception.DynamicFieldValidationException;
import com.shdatalink.contract.entity.CategoryDynamicField;
import com.shdatalink.contract.enums.BizModuleEnum;
import com.shdatalink.contract.enums.FieldTypeEnum;
import com.shdatalink.contract.service.CategoryService;
import com.shdatalink.contract.utils.CamelToUnderlineConvertUtil;
import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * 动态字段验证器，根据数据库配置的规则进行参数校验
 */
public class DynamicFieldValidator {

    /**
     * 校验指定品类的字段值
     *
     * @param categoryId  品类ID
     * @param fieldValues 字段值Map，key为fieldCode，value为字段值
     * @throws DynamicFieldValidationException 验证失败时抛出
     */
    public static void validate(BizModuleEnum bizModule, Long categoryId, Map<String, Object> fieldValues) throws DynamicFieldValidationException {
        if (fieldValues == null || fieldValues.isEmpty()) {
            return;
        }
        // 1. 获取该品类所有需要验证的字段配置
        String key = bizModule.name() + "_" + categoryId;
        Map<String, CategoryDynamicField> fieldConfigs = CategoryService.FIELD_CONFIGS_CACHE.get(key);
        if (fieldConfigs.isEmpty()) {
            return;
        }

        // 2. 逐个字段验证
        List<String> errorMessages = new ArrayList<>();
        fieldValues.forEach((fieldCode, value) -> {
            // 驼峰式转下划线
            String finalFieldCode = CamelToUnderlineConvertUtil.camelToUnderline(fieldCode);
            // 获取字段配置信息
            CategoryDynamicField config = fieldConfigs.get(finalFieldCode);
            // 执行验证并收集错误信息
            validateField(config, value, errorMessages);
            // 非必填字段如果为空，且有默认值，则填充默认值
            if (config != null
                    && StringUtils.isNotBlank(config.getDefaultValue())
                    && (value == null || (value instanceof String && StringUtils.isBlank((String) value)))) {
                value = config.getDefaultValue();
                fieldValues.put(fieldCode, value);
            }
        });

        // 3. 如果有错误，抛出异常
        if (!errorMessages.isEmpty()) {
            throw new DynamicFieldValidationException("参数验证失败", errorMessages);
        }
    }

    /**
     * 验证单个字段
     */
    private static void validateField(CategoryDynamicField config, Object value, List<String> errorMessages) {
        if (config == null) {
            return;
        }
        String fieldName = config.getFieldName();

        // 1. 非空验证
        if (config.getRequired()) {
            if (value == null || (value instanceof String && StringUtils.isBlank((String) value))) {
                errorMessages.add(fieldName + "不能为空");
                return;
            }
        }

        // 2. 类型转换与特定类型验证
        FieldTypeEnum fieldType = config.getFieldType();
        switch (fieldType) {
            case TEXT:
                validateTextField(config, String.valueOf(value), errorMessages);
                break;
            case NUMBER:
                validateNumberField(config, value, errorMessages);
                break;
            case BOOLEAN:
                validateBooleanField(config, value, errorMessages);
                break;
            case DATE:
                validateLocalDateField(config.getFieldCode(), value);
                break;
            case DATETIME:
                validateLocalDateTimeField(config.getFieldCode(), value);
                break;
            default:
                // 未知类型，不进行特定验证
                break;
        }


        // 3. 通用正则表达式验证
        if (config.getValidRule() != null && !config.getValidRule().isEmpty()) {
            if (!Pattern.matches(config.getValidRule(), value.toString())) {
                errorMessages.add(config.getValidMessage());
            }
        }

    }


    /**
     * 验证文本类型字段
     */
    private static void validateTextField(CategoryDynamicField config, String value, List<String> errorMessages) {
        if (StringUtils.isBlank(value)) {
            return;
        }
        // 长度验证
        if (config.getMinLength() != null && value.length() < config.getMinLength()) {
            errorMessages.add(config.getFieldName() + "长度不能小于" + config.getMinLength());
        }
        if (config.getMaxLength() != null && value.length() > config.getMaxLength()) {
            errorMessages.add(config.getFieldName() + "长度不能大于" + config.getMaxLength());
        }
    }

    /**
     * 验证数字类型字段
     */
    private static void validateNumberField(CategoryDynamicField config, Object value, List<String> errorMessages) {
        if (value == null) {
            return;
        }
        BigDecimal convertValue = convertToBigDecimal(config.getFieldCode(), value);
        if (convertValue == null) {
            return;
        }
        // 数值范围验证
        if (config.getMinValue() != null && convertValue.compareTo(config.getMinValue()) < 0) {
            errorMessages.add(config.getFieldCode() + "不能小于" + config.getMinValue());
        }
        if (config.getMaxValue() != null && convertValue.compareTo(config.getMaxValue()) > 0) {
            errorMessages.add(config.getFieldCode() + "不能大于" + config.getMaxValue());
        }
    }

    /**
     * 将值转换为BigDecimal
     */
    private static BigDecimal convertToBigDecimal(String fieldCode, Object value) {
        try {
            if (value == null) {
                return null;
            }
            if (value instanceof BigDecimal) {
                return (BigDecimal) value;
            }
            if (value instanceof Number) {
                return BigDecimal.valueOf(((Number) value).doubleValue());
            }
            if (value instanceof String) {
                return new BigDecimal((String) value);
            }
        } catch (Exception e) {
            throw new IllegalArgumentException(fieldCode + "必须为数值");
        }
        return null;
    }

    /**
     * 验证布尔类型字段
     */
    private static void validateBooleanField(CategoryDynamicField config, Object value, List<String> errorMessages) {
        if (value == null) {
            return;
        }
        if (value instanceof Boolean
                || ("true".equalsIgnoreCase(String.valueOf(value)) || "false".equalsIgnoreCase(String.valueOf(value)))) {
            return;
        }
        errorMessages.add(config.getFieldCode() + "值必须为Boolean类型");
    }

    /**
     * 校验字符串是否符合LocalDate格式（默认yyyy-MM-dd）
     */
    private static void validateLocalDateField(String fieldCode, Object value) {
        if (value == null) {
            return;
        }
        try {
            LocalDate.parse(String.valueOf(value), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        } catch (DateTimeParseException e) {
            throw new BizException(fieldCode + "日期格式不正确，请使用yyyy-MM-dd");
        }
    }

    /**
     * 校验字符串是否符合LocalDateTime格式
     */
    private static void validateLocalDateTimeField(String fieldCode, Object value) {
        if (value == null) {
            return;
        }
        try {
            LocalDateTime.parse(String.valueOf(value), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        } catch (DateTimeParseException e) {
            throw new BizException(fieldCode + "日期格式不正确，请使用yyy-MM-dd HH:mm:ss");
        }
    }
}
