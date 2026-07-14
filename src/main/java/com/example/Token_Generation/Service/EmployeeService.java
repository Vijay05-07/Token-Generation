package com.example.Token_Generation.Service;



import com.example.Token_Generation.Dto.EmployeeDto;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface EmployeeService {
    EmployeeDto setEmployee(EmployeeDto employeeDto);

    EmployeeDto getByID(Long id);

    EmployeeDto UpdateData(Long id, EmployeeDto employeeDto);

    EmployeeDto deleteData(Long id);

    List<EmployeeDto> findEmployee(Pageable pageable);
}
