package com.shdatalink.contract.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.shdatalink.contract.entity.Category;
import com.shdatalink.contract.entity.CategoryDynamicField;
import com.shdatalink.contract.enums.BizModuleEnum;
import com.shdatalink.contract.mapper.CategoryDynamicFieldMapper;
import com.shdatalink.contract.mapper.CategoryMapper;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryMapper categoryMapper;
    private final CategoryDynamicFieldMapper categoryDynamicFieldMapper;

    /**
     * 动态字段配置缓存
     */
    public static final Map<String, Map<String, CategoryDynamicField>> FIELD_CONFIGS_CACHE = new LinkedHashMap<>();


    @PostConstruct
    public void init() {
        initFieldConfigsCache();
    }

    /**
     * 查询所有字段配置并更新到缓存
     */
    private void initFieldConfigsCache() {
        List<Category> categoryList = categoryMapper.selectList(null);
        categoryList.forEach(category -> {
            Arrays.stream(BizModuleEnum.values()).forEach(bizModule -> {
                String key = bizModule.name() + "_" + category.getId();
                Map<String, CategoryDynamicField> configs = getValidFieldConfigs(bizModule, category.getId());
                FIELD_CONFIGS_CACHE.put(key, configs);
            });
        });
    }


    /**
     * 获取有效的字段配置
     */
    public Map<String, CategoryDynamicField> getValidFieldConfigs(BizModuleEnum bizModule, Long categoryId) {
        // 用于存储所有动态字段，键可以使用字段编码确保唯一性
        Map<String, CategoryDynamicField> fieldMap = new LinkedHashMap<>();
        // 递归获取当前分类及所有父分类的字段
        recursiveGetFields(bizModule, categoryId, fieldMap);
        return fieldMap;
    }

    /**
     * 递归获取分类及其父分类的动态字段
     *
     * @param categoryId 当前品类ID
     * @param fieldMap   用于存储结果的Map
     */
    private void recursiveGetFields(BizModuleEnum bizModule, Long categoryId, Map<String, CategoryDynamicField> fieldMap) {
        // 没有父分类了，结束递归
        if (categoryId == null) {
            return;
        }

        // 获取当前分类的动态字段
        List<CategoryDynamicField> currentFields = categoryDynamicFieldMapper.selectList(
                new LambdaQueryWrapper<CategoryDynamicField>()
                        .eq(CategoryDynamicField::getBizModule, bizModule)
                        .eq(CategoryDynamicField::getCategoryId, categoryId)
                        .eq(CategoryDynamicField::getStatus, true)
        );

        // 将当前分类的字段放入Map，这里假设fieldCode是唯一的
        for (CategoryDynamicField field : currentFields) {
            // 如果子分类和父分类有相同编码的字段，子分类字段会覆盖父分类的
            fieldMap.put(field.getFieldCode(), field);
        }

        // 获取父分类ID
        Category currentCategory = categoryMapper.selectById(categoryId);
        if (currentCategory == null) {
            return;
        }
        Long parentId = currentCategory.getParentId();

        // 递归处理父分类
        recursiveGetFields(bizModule, parentId, fieldMap);
    }

    /**
     * 根据品类ID获取其父品类
     *
     * @param categoryId 品类ID
     * @return 父品类对象
     * @throws IllegalArgumentException 如果分类ID对应的分类不存在，则抛出此异常
     */
    public Category getParentCategory(Long categoryId) {
        return Optional.ofNullable(categoryMapper.selectById(categoryId))
                .map(Category::getParentId)
                .map(categoryMapper::selectById)
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));
    }
}
