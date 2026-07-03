package com.redis.app.service;

import com.redis.app.dto.EmployeeDTO;

import java.util.List;

public interface EmployeeService {

    EmployeeDTO createEmployee(EmployeeDTO employeeDTO);

    EmployeeDTO updatedEmployee(Long id, EmployeeDTO employeeDTO);

    EmployeeDTO getEmployeeById(Long id);

    void deleteEmployeeById(Long id);

    List<EmployeeDTO> gelAllEmployees();
}
