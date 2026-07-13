package com.example.Token_Generation.Service;

import com.example.Token_Generation.Dto.EmployeeDto;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface EmployeeService {
    public EmployeeDto createEmployee(EmployeeDto employeeDto);
    public List<EmployeeDto> findEmployee(Pageable pageable);
}
