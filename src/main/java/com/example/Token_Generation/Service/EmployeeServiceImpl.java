package com.example.Token_Generation.Service;

import com.example.Token_Generation.Dto.EmployeeDto;
import com.example.Token_Generation.Entity.Employee;
import com.example.Token_Generation.Exceptions.EmployeeAlreadyPresentException;
import com.example.Token_Generation.Mapper.EmployeeMapper;
import com.example.Token_Generation.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;

public class EmployeeServiceImpl {
    EmployeeService employeeService;
    EmployeeRepository employeeRepository;
    @Autowired
    EmployeeMapper employeeMapper;

    public EmployeeServiceImpl(EmployeeService employeeService, EmployeeRepository employeeRepository) {
        this.employeeService = employeeService;
        this.employeeRepository = employeeRepository;
    }

    public EmployeeDto createEmployee(EmployeeDto employeeDto){
        Employee employee=employeeMapper.toEmployeeEntity(employeeDto);
        boolean present=employeeRepository.existEmployeeByEmail(employee.getEmpEmail());
        if(present){
            throw new EmployeeAlreadyPresentException("Employee Already present");
        }
        employeeRepository.save(employee);
        return employeeDto;
    }
    public List<EmployeeDto> getEmployees(){
        List<Employee> employeeList = new ArrayList<>(employeeRepository.findAll());

       List<EmployeeDto> employeeDtos=new ArrayList<>();
       for(Employee Employee:employeeList){
           EmployeeDto employeeDto=employeeMapper.toEmployeeDto(Employee);
           employeeDtos.add(employeeDto);
       }
       return employeeDtos;
    }

    @Override
    public List<EmployeeDto> findEmployee(Pageable pageable) {
        Page<Employee> employeePage = employeeRepository.findByActive(pageable);
        List<EmployeeDto> empList = new ArrayList<>();
        for (Employee person : employeePage) {
            EmployeeDto employeeDto = employeeMapper.toEmployeeDto(person);
            empList.add(employeeDto);
        }
        return empList;
    }
}
