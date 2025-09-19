package com.shdatalink.contract.utils;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.shdatalink.contract.dto.DynamicQueryParam;
import com.shdatalink.contract.entity.Contract;
import com.shdatalink.contract.enums.SearchTypeEnum;
import org.apache.commons.lang3.StringUtils;

import java.util.List;
import java.util.Objects;

/**
 * 动态查询工具类
 */
public class DynamicQueryUtils {

    /**
     * 将动态查询参数列表转换为泛型QueryWrapper
     *
     * @param <T>          实体类类型
     * @param params       动态查询参数列表
     * @return 构建好的QueryWrapper
     */

    public static <T> QueryWrapper<T> buildQueryWrapper(List<DynamicQueryParam> params) {
        QueryWrapper<T> queryWrapper = new QueryWrapper<>();
        return buildQueryWrapper(params, queryWrapper);
    }

    /**
     * 将动态查询参数列表转换为泛型QueryWrapper
     *
     * @param <T>          实体类类型
     * @param params       动态查询参数列表
     * @param queryWrapper 查询条件构造器
     * @return 构建好的QueryWrapper
     */
    public static <T> QueryWrapper<T> buildQueryWrapper(List<DynamicQueryParam> params, QueryWrapper<T> queryWrapper) {
        if (params == null || params.isEmpty()) {
            return queryWrapper;
        }

        for (DynamicQueryParam param : params) {
            String field = CamelToUnderlineConvertUtil.camelToUnderline(param.getField());
            Object value = param.getValue();
            SearchTypeEnum searchType = param.getSearchType();

            // 跳过空值
            if (Objects.isNull(value) || (value instanceof String && StringUtils.isBlank((String) value))) {
                continue;
            }

            // 默认为等于查询
            SearchTypeEnum actualSearchType = searchType != null ? searchType : SearchTypeEnum.eq;

            // 根据查询类型添加条件
            switch (actualSearchType) {
                case eq:
                    queryWrapper.eq(field, value);
                    break;
                case like:
                    queryWrapper.like(field, value);
                    break;
                case gt:
                    queryWrapper.gt(field, value);
                    break;
                case ge:
                    queryWrapper.ge(field, value);
                    break;
                case lt:
                    queryWrapper.lt(field, value);
                    break;
                case le:
                    queryWrapper.le(field, value);
                    break;
                case in:
                    queryWrapper.in(field, value);
                    break;
                case between:
                    // 此时value应为数组或List，包含两个元素
                    if (value instanceof List<?> betweenValues) {
                        if (betweenValues.size() >= 2) {
                            queryWrapper.between(field, betweenValues.get(0), betweenValues.get(1));
                        }
                    } else if (value instanceof Object[] betweenValues) {
                        if (betweenValues.length >= 2) {
                            queryWrapper.between(field, betweenValues[0], betweenValues[1]);
                        }
                    }
                    break;
                default:
                    throw new IllegalArgumentException("不支持的查询类型: " + actualSearchType);
            }
        }

        return queryWrapper;
    }
}

