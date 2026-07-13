package com.example.Token_Generation.Dto;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDto {
    @NotNull
    private String empName;
    @NotNull
    private String empEmail;
    @NotNull
    private Double salary;
    @NotNull
    private String status;
}
