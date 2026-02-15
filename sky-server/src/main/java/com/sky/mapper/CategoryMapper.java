package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.annotation.AutoFill;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import com.sky.entity.Employee;
import com.sky.enumeration.OperationType;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CategoryMapper {

    /**
     * Insert category
     * @param category category entity
     */
    @Insert("insert into category (id, type, name, sort, status, create_time, update_time, create_user, update_user)"
    + "values (#{id}, #{type}, #{name}, #{sort}, #{status}, #{createTime}, #{updateTime}, #{createUser}, #{updateUser})")
    @AutoFill(value = OperationType.INSERT)
    void insert(Category category);

    /**
     * Paginated category query
     * @param categoryPageQueryDTO query params
     * @return page
     */
    Page<Category> pageQuery(CategoryPageQueryDTO categoryPageQueryDTO);

    /**
     * Delete category by id
     * @param id category id
     */
    @Delete("delete from category where id = #{id}")
    void deleteById(Long id);

    /**
     * Update category
     * @param category category entity
     */
    @AutoFill(value = OperationType.UPDATE)
    void update(Category category);

    /**
     * List categories by type
     * @param type category type
     * @return category list
     */
    List<Category> list(Integer type);
}
