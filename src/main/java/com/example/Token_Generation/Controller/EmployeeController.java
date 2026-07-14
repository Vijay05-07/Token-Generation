package com.example.Token_Generation.Controller;


import com.example.Token_Generation.Dto.EmployeeDto;
import com.example.Token_Generation.Service.EmployeeServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    @Autowired
    public EmployeeServiceImpl employeeServiceImpl;

    @PostMapping("/createEmployee")
    public ResponseEntity<EmployeeDto> createEmployee(@RequestBody @Valid EmployeeDto employeeDto) {
        EmployeeDto employeeDto1 = employeeServiceImpl.setEmployee(employeeDto);
        return new ResponseEntity<>(
                employeeDto1,
                HttpStatus.CREATED
        );
    }

    @GetMapping("/getEmployeeById/{id}")
    public EmployeeDto getById(@PathVariable Long id) {
        return employeeServiceImpl.getByID(id);

    }

    @PutMapping("/updateEmployee/{id}")
    public ResponseEntity<EmployeeDto> updateEmployee(@PathVariable Long id, @RequestBody EmployeeDto employeeDto) {
        EmployeeDto employeeDto1 = employeeServiceImpl.UpdateData(id, employeeDto);
        return new ResponseEntity<>(
                employeeDto1,
                HttpStatus.OK
        );
    }

    @DeleteMapping("/deleteEmployee/{id}")
    public EmployeeDto deleteEmployee(@PathVariable Long id) {
        return employeeServiceImpl.deleteData(id);
    }

    @GetMapping("/getEmployee")
    public List<EmployeeDto> getAllEmployee(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size, @RequestParam(defaultValue = "emp_name") String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return employeeServiceImpl.findEmployee(pageable);
    }
}

