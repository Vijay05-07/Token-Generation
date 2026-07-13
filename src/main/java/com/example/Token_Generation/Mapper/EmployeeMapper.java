package com.example.Token_Generation.Mapper;

import com.example.Token_Generation.Dto.EmployeeDto;
import com.example.Token_Generation.Entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;

public class EmployeeMapper {
    @Autowired
    EmployeeDto employeeDto;
    Employee employee;
    public EmployeeDto toEmployeeDto(Employee employee){
      employeeDto.setEmpName(employee.getEmpName());
      employeeDto.setEmpEmail(employee.getEmpEmail());
      employeeDto.setSalary(employee.getSalary());
      employeeDto.setStatus(employee.getStatus());

      return employeeDto;
    }
    public Employee toEmployeeEntity(EmployeeDto employeeDto){
        employeeDto.setEmpEmail(employee.getEmpName());
        employeeDto.setEmpName(employee.getEmpName());
        employeeDto.setSalary(employee.getSalary());
        employeeDto.setStatus(employee.getStatus());
        return employee;
    }

}
