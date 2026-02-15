package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.annotation.AutoFill;
import com.sky.dto.EmployeePageQueryDTO;
import com.sky.entity.Employee;
import com.sky.enumeration.OperationType;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface EmployeeMapper {

    /**
     * Get employee by username
     * @param username username
     * @return employee
     */
    @Select("select * from employee where username = #{username}")
    Employee getByUsername(String username);

    /**
     * Insert employee
     * @param employee employee entity
     */
    @Insert("insert into employee (name, username, password, phone, sex, id_number, create_time, update_time, create_user, update_user, status)" + "" +
            "values" +
    "(#{name}, #{username},#{password},#{phone},#{sex},#{idNumber},#{createTime},#{updateTime},#{createUser},#{updateUser},#{status})")
    @AutoFill(value = OperationType.INSERT)
    void insert(Employee employee);

    /**
     * Paginated query (dynamic SQL in XML)
     * @param employeePageQueryDTO query params
     * @return page
     */
    Page<Employee> pageQuery(EmployeePageQueryDTO employeePageQueryDTO);

    /**
     * Update employee by id (dynamic fields)
     * @param employee employee entity
     */
    @AutoFill(value = OperationType.UPDATE)
    void update(Employee employee);

    /**
     * Get employee by id
     * @param id employee id
     * @return employee
     */
    @Select("select * from employee where id = #{id}")
    Employee getById(Long id);
}
