package com.sky.mapper;

import com.sky.entity.DishFlavor;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DishFlavorMapper {
    /**
     * Batch insert flavors
     * @param flavors flavor list
     */
    void insertBatch(List<DishFlavor> flavors);

    /**
     * Delete flavors by dish id
     * @param dishId dish id
     */
    @Delete("delete from dish_flavor where dish_id = #{dishId}")
    void deleteByDishId(Long dishId);

    /**
     * Batch delete flavors by dish ids
     * @param dishIds dish ids
     */
    void deleteByDishIds(List<Long> dishIds);

    /**
     * Get flavors by dish id
     * @param dishId dish id
     * @return flavor list
     */
    @Select("select * from dish_flavor where dish_id = #{dishId}")
    List<DishFlavor> getByDishId(Long dishId);
}
