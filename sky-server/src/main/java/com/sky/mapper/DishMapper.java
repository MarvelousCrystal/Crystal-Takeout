package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.annotation.AutoFill;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.enumeration.OperationType;
import com.sky.vo.DishVO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DishMapper {

    /**
     * Count dishes by category id
     * @param categoryId category id
     * @return count
     */
    @Select("select count(id) from dish where category_id = #{categoryId}")
    Integer countByCategoryId(Long categoryId);

    /**
     * Insert dish (common fields auto-filled)
     * @param dish dish entity
     */
    @AutoFill(value = OperationType.INSERT)
    void insert(Dish dish);

    /**
     * Paginated dish query
     * @param dishPageQueryDTO query params
     * @return page of DishVO
     */
    Page<DishVO> pageQuery(DishPageQueryDTO dishPageQueryDTO);

    /**
     * Get dish by id
     * @param id dish id
     * @return dish
     */
    @Select("select * from dish where id = #{id}")
    Dish getById(Long id);

    /**
     * Delete dish by id
     * @param id dish id
     */
    @Delete("delete from dish where id = #{id}")
    void deleteById(Long id);

    /**
     * Batch delete dishes by ids
     * @param ids dish ids
     */
    void deleteByIds(List<Long> ids);

    /**
     * Update dish
     * @param dish dish entity
     */
    @AutoFill(value = OperationType.UPDATE)
    void update(Dish dish);
}
