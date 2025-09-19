package com.shdatalink.contract.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.shdatalink.contract.entity.Category;
import com.shdatalink.contract.entity.Contract;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CategoryMapper extends BaseMapper<Category> {
}
