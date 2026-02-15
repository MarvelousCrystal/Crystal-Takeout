package com.sky.mapper;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SetmealDishMapper {
    /**
     * Get setmeal ids by dish ids
     * @param dishIds dish ids
     * @return setmeal id list
     */
    List<Long> getSetmealIdsByDishIds(List<Long> dishIds);
}
