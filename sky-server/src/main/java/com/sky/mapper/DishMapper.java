package com.sky.mapper;

import org.apache.ibatis.annotations.Select;

/**
 * @Description DishMapper
 * @Author YHG
 * @Date 2026 - 04 - 21 - 20:05
 */
public interface DishMapper {
    /**
     * 根据分类id查询菜品数量
     * @param categoryId
     * @return
     */
    @Select("select count(id) from dish where category_id = #{categoryId}")
    Integer countByCategoryId(Long categoryId);
}
