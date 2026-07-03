package com.redis.app.mapper;

import com.redis.app.dto.EmployeeDTO;
import com.redis.app.entity.Employee;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {

    public Employee toEntity(EmployeeDTO employeeDTO) {

        if(employeeDTO==null)
            return null;

        Employee employee = new Employee();
        employee.setFirstName(employeeDTO.getFirstName());
        employee.setLastName(employeeDTO.getLastName());
        employee.setEmail(employeeDTO.getEmail());
        employee.setCity(employeeDTO.getCity());
        return employee;
    }

    public EmployeeDTO toDTO(Employee employee) {

        if(employee==null)
            return null;

        EmployeeDTO employeeDTO = new EmployeeDTO();
        employeeDTO.setFirstName(employee.getFirstName());
        employeeDTO.setLastName(employee.getLastName());
        employeeDTO.setEmail(employee.getEmail());
        employeeDTO.setCity(employee.getCity());
        return employeeDTO;
    }

    public void updateEntityFromDTO(Employee employee, EmployeeDTO employeeDTO) {

        if(employeeDTO==null || employee==null)
            return;

        employee.setFirstName(employeeDTO.getFirstName());
        employee.setLastName(employeeDTO.getLastName());
        employee.setEmail(employeeDTO.getEmail());
        employee.setCity(employeeDTO.getCity());
    }
}
