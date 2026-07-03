package com.redis.app.service.impl;

import com.redis.app.dto.EmployeeDTO;
import com.redis.app.entity.Employee;
import com.redis.app.exception.AlreadyExistException;
import com.redis.app.exception.ResourceNotFoundException;
import com.redis.app.mapper.EmployeeMapper;
import com.redis.app.repository.EmployeeRepository;
import com.redis.app.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    @Override
    public EmployeeDTO createEmployee(EmployeeDTO employeeDTO) {
        log.info("createEmployee method got called");

        boolean existByEmail = employeeRepository.existsByEmail(employeeDTO.getEmail());
        if(existByEmail)
            throw new AlreadyExistException("Employee already exist");
        Employee employee = employeeMapper.toEntity(employeeDTO);
        Employee savedEmployee = employeeRepository.save(employee);
        return employeeMapper.toDTO(savedEmployee);

    }

    @Override
    public EmployeeDTO updatedEmployee(Long id, EmployeeDTO employeeDTO) {
        log.info("updateEmployee method got called");
        boolean existByEmail = employeeRepository.existsByEmail(employeeDTO.getEmail());
        if(existByEmail)
            throw new AlreadyExistException("Employee already exist");
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Employee not found"));
        employeeMapper.updateEntityFromDTO(employee, employeeDTO);
        Employee updatedEmployee = employeeRepository.save(employee);
        return employeeMapper.toDTO(updatedEmployee);
    }

    @Override
    public EmployeeDTO getEmployeeById(Long id) {
        log.info("getEmployeeById method got called with id : {}", id);
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Employee not found"));
        return employeeMapper.toDTO(employee);
    }

    @Override
    public void deleteEmployeeById(Long id) {
        log.info("deleteEmployeeById method got called with id : {}", id);
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Employee not found"));
        employeeRepository.delete(employee);
    }

    @Override
    public List<EmployeeDTO> gelAllEmployees() {
        log.info("getAllEmployees method got called");
        return employeeRepository.findAll()
                .stream()
                .map(employeeMapper::toDTO)
                .toList();
    }
}
