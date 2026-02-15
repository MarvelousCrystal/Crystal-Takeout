package com.sky.service;

import com.sky.dto.EmployeeDTO;
import com.sky.dto.EmployeeLoginDTO;
import com.sky.dto.EmployeePageQueryDTO;
import com.sky.entity.Employee;
import com.sky.result.PageResult;

public interface EmployeeService {

    /**
     * Employee login
     * @param employeeLoginDTO login DTO
     * @return employee entity
     */
    Employee login(EmployeeLoginDTO employeeLoginDTO);

    /**
     * Add new employee
     * @param employeeDTO employee data
     */
    void save(EmployeeDTO employeeDTO);

    /**
     * Paginated query
     * @param employeePageQueryDTO query params
     * @return page result
     */
    PageResult pageQuery(EmployeePageQueryDTO employeePageQueryDTO);

    /**
     * Enable or disable employee account
     * @param status status (1=enable, 0=disable)
     * @param id employee id
     */
    void startOrstop(Integer status, Long id);

    /**
     * Get employee by id
     * @param id employee id
     * @return employee
     */
    Employee getById(Long id);

    /**
     * Update employee
     * @param employeeDTO employee data
     */
    void update(EmployeeDTO employeeDTO);
}
