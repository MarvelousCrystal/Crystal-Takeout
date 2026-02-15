package com.sky.service;

import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import com.sky.result.PageResult;

import java.util.List;

public interface CategoryService {

    /**
     * Add new category
     * @param categoryDTO category data
     */
    void save(CategoryDTO categoryDTO);

    /**
     * Paginated category query
     * @param categoryPageQueryDTO query params
     * @return page result
     */
    PageResult page(CategoryPageQueryDTO categoryPageQueryDTO);

    /**
     * Delete category by id
     * @param id category id
     */
    void deleteById(Long id);

    /**
     * Update category
     * @param categoryDTO category data
     */
    void update(CategoryDTO categoryDTO);

    /**
     * Enable or disable category
     * @param status status (1=enable, 0=disable)
     * @param id category id
     */
    void startOrStop(Integer status, Long id);

    /**
     * List categories by type
     * @param type category type
     * @return category list
     */
    List<Category> list(Integer type);
}
