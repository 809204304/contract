package com.shdatalink.contract.service.handler;

import com.fasterxml.jackson.core.type.TypeReference;
import com.shdatalink.contract.entity.CategoryDynamicField;
import com.shdatalink.contract.enums.BizModuleEnum;
import com.shdatalink.contract.service.CategoryService;
import com.shdatalink.contract.utils.CamelToUnderlineConvertUtil;
import com.shdatalink.contract.utils.JsonUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class DynamicFieldHandler {

    /**
     * 动态字段序列化成JSON字符串
     *
     * @param bizModule     业务模块枚举
     * @param categoryId    分类ID
     * @param dynamicFields 动态字段映射
     */
    public static String serialize(BizModuleEnum bizModule, Long categoryId, Map<String, Object> dynamicFields) {
        if (bizModule == null || dynamicFields == null) {
            return null;
        }

        String key = bizModule.name() + "_" + categoryId;
        Map<String, CategoryDynamicField> fieldConfigMap = CategoryService.FIELD_CONFIGS_CACHE.get(key);
        if (fieldConfigMap == null || fieldConfigMap.isEmpty()) {
            return null;
        }

        Map<String, Object> map = new LinkedHashMap<>();
        fieldConfigMap.forEach((fieldCode, fieldConfig) -> {
            String camelFieldCode = CamelToUnderlineConvertUtil.underlineToCamel(fieldCode, true);
            map.put(fieldCode, dynamicFields.getOrDefault(camelFieldCode, null));
        });

        return JsonUtils.toJsonString(map);
    }


    /**
     * 将动态字段 JSON 字符串反序列化为一个 Map
     *
     * @param bizModule         业务模块枚举
     * @param categoryId        分类 ID
     * @param dynamicFieldsJson 动态字段 JSON 字符串
     */
    public static Map<String, Object> deserialize(BizModuleEnum bizModule, Long categoryId, String dynamicFieldsJson) {
        if (categoryId == null || StringUtils.isBlank(dynamicFieldsJson)) {
            return Collections.emptyMap();
        }
        Map<String, Object> dynamicFields = JsonUtils.parseObject(dynamicFieldsJson, new TypeReference<>() {
        });
        if (dynamicFields == null || dynamicFields.isEmpty()) {
            return Collections.emptyMap();
        }
        String key = bizModule.name() + "_" + categoryId;
        Map<String, CategoryDynamicField> fieldConfigMap = CategoryService.FIELD_CONFIGS_CACHE.get(key);

        Map<String, Object> map = new LinkedHashMap<>();
        fieldConfigMap.forEach((fieldCode, fieldConfig)
                -> map.put(CamelToUnderlineConvertUtil.underlineToCamel(fieldCode, true), dynamicFields.getOrDefault(fieldCode, null)));
        return map;
    }
}
