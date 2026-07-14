package com.example.Token_Generation.Dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class EmployeeDto {
    @NotNull
    @Pattern(regexp = "^[a-zA-Z ]+$", message = "Please enter only Alphabets")
    private String empName;
    @Email
    @NotNull
    private String email;
    @Pattern(regexp = "^[0-9]+$", message = "Please enter only numbers")
    @NotNull
    private String empSalary;
    @Pattern(regexp = "^(?i)(ACTIVE|INACTIVE)$",message = "Status must be 'ACTIVE' or 'INACTIVE' format")
    @NotNull
    private String status;
}

