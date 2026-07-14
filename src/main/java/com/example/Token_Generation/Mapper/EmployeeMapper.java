package com.example.Token_Generation.Mapper;


import com.example.Token_Generation.Dto.EmployeeDto;
import com.example.Token_Generation.Entity.Employee;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Locale;


@Component
@Slf4j
public class EmployeeMapper {

    public EmployeeDto toEmployeeDto(Employee employee) {
        EmployeeDto employeeDto = new EmployeeDto();
        employeeDto.setEmail(employee.getEmail());
        String salary=String.valueOf(employee.getEmpSalary());
        employeeDto.setEmpSalary(salary);
        employeeDto.setEmpName(employee.getName());
        employeeDto.setStatus(employee.getStatus());
        log.info("hello world");
        employeeDto.setStatus(employee.getStatus());
        return employeeDto;
    }

    public Employee toEntity(EmployeeDto employeeDto) {
        Employee employee = new Employee();
        employee.setName(employeeDto.getEmpName());
        employee.setEmail(employeeDto.getEmail());
        Double salary=Double.parseDouble(employeeDto.getEmpSalary());
        employee.setEmpSalary(salary);
        employee.setStatus(employeeDto.getStatus().toLowerCase(Locale.ROOT));
        return employee;
    }
}
