package com.sky.mapper;

import com.sky.entity.Category;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @Description SetmealMapper
 * @Author YHG
 * @Date 2026 - 04 - 21 - 20:16
 */
public interface SetmealMapper {

    @Select("select count(id) from setmeal where category_id = #{categoryId}")
    Integer countByCategoryId(Long id);

    List<Category> list(Integer type);
}
