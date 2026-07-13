package com.example.Token_Generation.Controller;

import com.example.Token_Generation.Dto.EmployeeDto;
import com.example.Token_Generation.Service.EmployeeServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    EmployeeServiceImpl employeeServiceImpl;

    public EmployeeController(EmployeeServiceImpl employeeServiceImpl) {
        this.employeeServiceImpl = employeeServiceImpl;
    }

    @PostMapping("/RegisterEmployee")
    public ResponseEntity<EmployeeDto> registerEmployee(@RequestBody EmployeeDto employeeDto){
        EmployeeDto employeeDto1=employeeServiceImpl.createEmployee(employeeDto);
        return new ResponseEntity<>(
            employeeDto1, HttpStatus.CREATED
        );
    }
    @GetMapping("/getEmployee")
    public List<EmployeeDto> getAllEmployee(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size, @RequestParam(defaultValue = "emp_name") String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return employeeServiceImpl.findEmployee(pageable);
    }
}
