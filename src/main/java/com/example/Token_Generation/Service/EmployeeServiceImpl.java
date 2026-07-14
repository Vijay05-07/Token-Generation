package com.example.Token_Generation.Service;

import com.example.Token_Generation.Dto.EmployeeDto;
import com.example.Token_Generation.Entity.Employee;
import com.example.Token_Generation.Entity.Users;
import com.example.Token_Generation.Exceptions.EmployeeFoundException;
import com.example.Token_Generation.Exceptions.EmployeeNotFoundException;
import com.example.Token_Generation.Mapper.EmployeeMapper;
import com.example.Token_Generation.Repository.EmployeeRepository;
import com.example.Token_Generation.Repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;
    private final UserRepository userRepository;


    public EmployeeServiceImpl(EmployeeRepository employeeRepository,
                               EmployeeMapper employeeMapper,
                               UserRepository userRepository) {
        this.employeeRepository = employeeRepository;
        this.employeeMapper = employeeMapper;
        this.userRepository = userRepository;
    }
    @Override
    public EmployeeDto setEmployee(EmployeeDto employeeDto) {
        String currentUsername = SecurityContextHolder.getContext().getAuthentication().getName();
        Users users = userRepository.findByUsername(currentUsername)
                .orElseThrow(() -> new RuntimeException("Logged-in user account not found."));
        Employee employee = employeeMapper.toEntity(employeeDto);
        boolean exist = employeeRepository.existsEmployeeByEmail(employee.getEmail());
        if (exist) {
            throw new EmployeeFoundException("Employee already present");
        } else {
            employee.setUser(users);
            employee.setUpdatedAt(LocalDateTime.now());
            employee.setCreatedAt(LocalDateTime.now());
            employeeRepository.save(employee);
        }
        return employeeDto;
    }
    @Override
    public EmployeeDto getByID(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not present"));
        return employeeMapper.toEmployeeDto(employee);
    }
    @Override
    public EmployeeDto UpdateData(Long id, EmployeeDto employeeDto) {
        Employee employee = employeeMapper.toEntity(employeeDto);
        Employee oldData = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));

        if (employee.getName() != null) {
            oldData.setName(employee.getName());
        }
        if (employee.getEmail() != null) {
            oldData.setEmail(employee.getEmail());
        }
        if (employee.getEmpSalary() != null) {
            oldData.setEmpSalary(employee.getEmpSalary());
        }
        if (employee.getStatus() != null) {
            oldData.setStatus(employee.getStatus());
        }

        oldData.setUpdatedAt(LocalDateTime.now());
        employeeRepository.save(oldData);
        return employeeMapper.toEmployeeDto(oldData);
    }
    @Override
    public EmployeeDto deleteData(Long id) {
        Employee oldData = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));
        oldData.setStatus("inactive");
        employeeRepository.save(oldData);
        return employeeMapper.toEmployeeDto(oldData);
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
