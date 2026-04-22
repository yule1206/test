package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.annotation.AutoFill;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import com.sky.enumeration.OperationType;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;

import java.util.List;

/**
 * @Description CategoryMapper
 * @Author YHG
 * @Date 2026 - 04 - 21 - 20:08
 */

public interface CategoryMapper {
    /**
     * 插入数据
     * @param category
     */
    @Insert("insert into category (type, name, sort, create_time, update_time)" +
            " values " +
            "(#{type}, #{name}, #{sort}, #{createTime}, #{updateTime})")
    @AutoFill(value = OperationType.INSERT)

    void insert(Category category);

    /**
     * 分页查询
     * @param categoryPageQueryDTO
     * @return
     */
    Page<Category> pageQuery(CategoryPageQueryDTO categoryPageQueryDTO);

    /**
     * 根据id删除分类
     * @param id
     */
    @Delete("delete from category where id = #{id}")
    void deleteById(Long id);

    /**
     * 根据id修改分类
     * @param category
     */
    @AutoFill(value = OperationType.UPDATE)
    void update(Category category);


    /**
     * 根据类型查询分类
     * @param type
     * @return
     */
    List<Category> list(Insert type);
}
