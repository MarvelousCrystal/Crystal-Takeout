package com.sky.service;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.result.PageResult;
import com.sky.vo.DishVO;

import java.util.List;

public interface DishService {
    public void saveWithFlavor(DishDTO dishDTO);

    /**
     * Paginated dish query
     * @param dishPageQueryDTO query params
     * @return page result
     */
    PageResult pageQuery(DishPageQueryDTO dishPageQueryDTO);

    void deleteBatch(List<Long> ids);

    /**
     * Get dish by id with flavor data
     * @param id dish id
     * @return dish VO with flavors
     */
    DishVO getByIdWithFlavor(Long id);

    /**
     * Update dish and its flavors by id
     * @param dishDTO dish data
     */
    void updateWithFlavor(DishDTO dishDTO);
}
